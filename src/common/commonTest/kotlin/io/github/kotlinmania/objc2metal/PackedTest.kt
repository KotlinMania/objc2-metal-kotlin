// port-lint: tests packed.rs
package io.github.kotlinmania.objc2metal

import io.github.kotlinmania.objc2metal.generated.MTLPackedFloat4x3
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import kotlin.test.Test
import kotlin.test.assertEquals

class PackedTest {
    @Test
    fun test_packed_float() {
        assertEquals(
            "{_MTLPackedFloat4x3=[4{_MTLPackedFloat3=(?={?=fff}[3f])}]}",
            MTLPackedFloat4x3.ENCODING,
        )
        assertEquals(
            "{_MTLPackedFloat3=(?={?=fff}[3f])}",
            MTLPackedFloat3.ENCODING,
        )

        val layout = MTLPackedFloat3.typeLayout()
        assertEquals(12L, layout.sizeBytes)
        assertEquals(4L, layout.alignBytes)

        val original = MTLPackedFloat3(1.25f, -2.5f, 3.75f)
        val bytes = ByteArray(12)
        layout.writeBytes(bytes, 0, original)
        assertEquals(original, layout.readBytes(bytes, 0))

        val addr = kmAllocZeroed(layout.sizeBytes, layout.alignBytes)
        try {
            layout.writeNative(addr, original)
            assertEquals(original, layout.readNative(addr))
        } finally {
            kmDealloc(addr, layout.sizeBytes, layout.alignBytes)
        }
    }
}
