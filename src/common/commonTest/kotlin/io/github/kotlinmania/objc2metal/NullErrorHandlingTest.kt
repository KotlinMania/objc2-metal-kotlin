// port-lint: tests tests/null_error_handling.rs
package io.github.kotlinmania.objc2metal

import io.github.kotlinmania.objc2foundation.NSString
import io.github.kotlinmania.objc2foundation.generated.NSURL
import io.github.kotlinmania.objc2metal.generated.MTLBinaryArchiveDescriptor
import io.github.kotlinmania.objc2metal.generated.MTLCreateSystemDefaultDevice
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class NullErrorHandlingTest {
    @Test
    fun test() {
        val device = MTLCreateSystemDefaultDevice() ?: return
        val archiveResult = device.newBinaryArchiveWithDescriptor(MTLBinaryArchiveDescriptor.new())
        val binaryArchive = archiveResult.ok() ?: return

        val metalLib = assertNotNull(NSURL.URLWithString(NSString("file://missing.metallib")))
        val serializeResult = binaryArchive.serializeToURL(metalLib)
        assertTrue(serializeResult.isErr(), "Expected serializeToURL to fail for missing.metallib")
        val err = assertNotNull(serializeResult.err())
        val domain = err.domain().rawString
        if (domain == "__objc2.missingError") {
            assertEquals(0L, err.code())
        } else {
            assertEquals("MTLBinaryArchiveDomain", domain)
        }
    }
}
