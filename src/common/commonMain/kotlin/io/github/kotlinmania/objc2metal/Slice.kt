// port-lint: source slice.rs
package io.github.kotlinmania.objc2metal

import io.github.kotlinmania.objc2foundation.NSUInteger
import io.github.kotlinmania.objc2metal.generated.MTLRenderCommandEncoder
import io.github.kotlinmania.objc2metal.generated.MTLViewport
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.nonnull.NonNull
import io.github.kotlinmania.rustlang.core.slice.asPtr

internal fun <T> sliceToPtrCount(slice: List<T>): Pair<NonNull, NSUInteger> {
    val ptr: ConstPtr = slice.asPtr()
    val mutPtr = MutPtr(ptr.rawAddress, ptr.rawMeta)
    return Pair(NonNull.newUnchecked(mutPtr), slice.size.toULong())
}

interface MTLRenderCommandEncoderSliceExt : MTLRenderCommandEncoder {
    override fun setViewports(viewports: List<MTLViewport>) {
        val (ptr, count) = sliceToPtrCount(viewports)
        setViewportsCount(ptr, count)
    }
}
