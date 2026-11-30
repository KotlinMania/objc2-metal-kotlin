// port-lint: tests tests/runs_with_core_graphics.rs
package io.github.kotlinmania.objc2metal

import io.github.kotlinmania.objc2foundation.NSRange
import io.github.kotlinmania.objc2foundation.NSString
import io.github.kotlinmania.objc2metal.generated.MTLCommandBufferStatus
import io.github.kotlinmania.objc2metal.generated.MTLCompileOptions
import io.github.kotlinmania.objc2metal.generated.MTLCreateSystemDefaultDevice
import io.github.kotlinmania.objc2metal.generated.MTLResourceOptions
import io.github.kotlinmania.objc2metal.generated.MTLSize
import io.github.kotlinmania.rustlang.core.intrinsics.kmLoadU8
import io.github.kotlinmania.rustlang.core.intrinsics.kmStoreU8
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class RunsWithCoreGraphicsTest {
    @Test
    fun test_create_default() {
        val device = MTLCreateSystemDefaultDevice() ?: return
        assertTrue(device.name().rawString.isNotEmpty())

        val buffer = assertNotNull(device.newBufferWithLength(64uL, MTLResourceOptions.StorageModeShared))
        assertEquals(64uL, buffer.length())
        val rawAddr = buffer.contents().asPtr().rawAddress
        assertTrue(rawAddr != 0L)
        kmStoreU8(rawAddr, 0x2Au)
        kmStoreU8(rawAddr + 1L, 0x7Fu)
        assertEquals(0x2Au.toUByte(), kmLoadU8(rawAddr))
        assertEquals(0x7Fu.toUByte(), kmLoadU8(rawAddr + 1L))

        val queue = assertNotNull(device.newCommandQueue())
        val cmdBuf = assertNotNull(queue.commandBuffer())
        val blit = assertNotNull(cmdBuf.blitCommandEncoder())
        blit.fillBuffer(buffer, NSRange(8uL, 4uL), 0xABu)
        blit.endEncoding()
        cmdBuf.commit()
        cmdBuf.waitUntilCompleted()
        assertEquals(MTLCommandBufferStatus.Completed, cmdBuf.status())
        assertEquals(0xABu.toUByte(), kmLoadU8(rawAddr + 8L))
        assertEquals(0xABu.toUByte(), kmLoadU8(rawAddr + 11L))

        val shaderSrc =
            NSString(
                """
                #include <metal_stdlib>
                using namespace metal;
                kernel void add_one(device uchar *buf [[buffer(0)]], uint id [[thread_position_in_grid]]) {
                    buf[id] = buf[id] + 1;
                }
                """.trimIndent(),
            )
        val lib = device.newLibraryWithSource(shaderSrc, MTLCompileOptions.new()).ok()
        if (lib != null) {
            val fn = assertNotNull(lib.newFunctionWithName(NSString("add_one")))
            val pipeline = device.newComputePipelineStateWithFunction(fn).ok()
            if (pipeline != null) {
                val computeCmd = assertNotNull(queue.commandBuffer())
                val encoder = assertNotNull(computeCmd.computeCommandEncoder())
                encoder.setComputePipelineState(pipeline)
                encoder.setBuffer(buffer, 0uL, 0uL)
                encoder.dispatchThreadgroups(MTLSize(1uL, 1uL, 1uL), MTLSize(2uL, 1uL, 1uL))
                encoder.endEncoding()
                computeCmd.commit()
                computeCmd.waitUntilCompleted()
                assertEquals(0x2Bu.toUByte(), kmLoadU8(rawAddr))
                assertEquals(0x80u.toUByte(), kmLoadU8(rawAddr + 1L))
            }
        }
    }

    @Test
    fun get_all() {
        val devices = MTLCopyAllDevices()
        val defaultDevice = MTLCreateSystemDefaultDevice()
        if (defaultDevice != null) {
            assertTrue(devices.count() >= 1uL)
            assertTrue(
                devices
                    .objectAtIndex(0uL)
                    .name()
                    .rawString
                    .isNotEmpty(),
            )
        }
    }
}
