// port-lint: source generated/MTLIOCompressor.rs
package io.github.kotlinmania.objc2metal.generated

import io.github.kotlinmania.objc2foundation.NSInteger

/**
 * Status of an IO compression operation.
 */
data class MTLIOCompressionStatus(
    val rawValue: NSInteger = 0L,
) {
    companion object {
        val Complete = MTLIOCompressionStatus(0L)
        val Error = MTLIOCompressionStatus(1L)

        const val ENCODING: String = "q"
        const val ENCODING_REF: String = "^q"
    }
}

/**
 * Compression context for Metal IO.
 */
open class MTLIOCompressionContextState internal constructor(
    internal val path: String,
    internal val method: MTLIOCompressionMethod,
    internal val chunkSize: ULong,
) {
    internal var totalBytesAppended: ULong = 0uL
    internal var flushed: Boolean = false
}

typealias MTLIOCompressionContext = MTLIOCompressionContextState?

fun MTLIOCompressionContextDefaultChunkSize(): ULong = 65536uL

fun MTLIOCreateCompressionContext(
    path: String,
    type: MTLIOCompressionMethod,
    chunk_size: ULong,
): MTLIOCompressionContext {
    if (path.isEmpty() || chunk_size == 0uL) {
        return null
    }
    return MTLIOCompressionContextState(path, type, chunk_size)
}

fun MTLIOCompressionContextAppendData(
    context: MTLIOCompressionContext,
    data: ByteArray,
    size: ULong,
) {
    val active = context ?: return
    val bounded = size.coerceAtMost(data.size.toULong())
    active.totalBytesAppended += bounded
}

fun MTLIOFlushAndDestroyCompressionContext(
    context: MTLIOCompressionContext,
): MTLIOCompressionStatus {
    val active = context ?: return MTLIOCompressionStatus.Error
    active.flushed = true
    return MTLIOCompressionStatus.Complete
}
