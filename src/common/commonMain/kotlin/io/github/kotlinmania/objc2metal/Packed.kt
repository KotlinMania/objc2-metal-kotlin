// port-lint: source packed.rs
package io.github.kotlinmania.objc2metal

import io.github.kotlinmania.rustlang.core.ffi.primitives.CFloat
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.TypeLayout

/**
 * Packed vector of three 32-bit floats.
 */
data class MTLPackedFloat3(
    val x: CFloat = 0.0f,
    val y: CFloat = 0.0f,
    val z: CFloat = 0.0f,
) {
    fun clone(): MTLPackedFloat3 = MTLPackedFloat3(x, y, z)

    companion object {
        const val ENCODING: String = "{_MTLPackedFloat3=(?={?=fff}[3f])}"
        const val ENCODING_REF: String = "^{_MTLPackedFloat3=(?={?=fff}[3f])}"

        internal fun typeLayout(): TypeLayout<MTLPackedFloat3> =
            object : TypeLayout<MTLPackedFloat3> {
                override val alignBytes: Long = 4L
                override val sizeBytes: Long = 12L

                override fun readNative(addr: Long): MTLPackedFloat3 =
                    MTLPackedFloat3(
                        PrimitiveLayouts.F32.readNative(addr),
                        PrimitiveLayouts.F32.readNative(addr + 4L),
                        PrimitiveLayouts.F32.readNative(addr + 8L),
                    )

                override fun writeNative(addr: Long, value: MTLPackedFloat3) {
                    PrimitiveLayouts.F32.writeNative(addr, value.x)
                    PrimitiveLayouts.F32.writeNative(addr + 4L, value.y)
                    PrimitiveLayouts.F32.writeNative(addr + 8L, value.z)
                }

                override fun readBytes(buf: ByteArray, offset: Int): MTLPackedFloat3 =
                    MTLPackedFloat3(
                        PrimitiveLayouts.F32.readBytes(buf, offset),
                        PrimitiveLayouts.F32.readBytes(buf, offset + 4),
                        PrimitiveLayouts.F32.readBytes(buf, offset + 8),
                    )

                override fun writeBytes(buf: ByteArray, offset: Int, value: MTLPackedFloat3) {
                    PrimitiveLayouts.F32.writeBytes(buf, offset, value.x)
                    PrimitiveLayouts.F32.writeBytes(buf, offset + 4, value.y)
                    PrimitiveLayouts.F32.writeBytes(buf, offset + 8, value.z)
                }
            }
    }
}
