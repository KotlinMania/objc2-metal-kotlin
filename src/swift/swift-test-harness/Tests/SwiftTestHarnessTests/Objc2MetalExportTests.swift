import Testing
import Objc2Metal

@Suite("Objc2Metal Behavioral Export Tests")
struct Objc2MetalExportTests {
    @Test("MTLSize, MTLOrigin, and MTLRegion geometry constructors preserve coordinates")
    func geometryTypesExportCleanly() {
        let region = generated.MTLRegion.Companion.shared.make3D(
            x: 2,
            y: 4,
            z: 6,
            width: 64,
            height: 32,
            depth: 8
        )
        #expect(region.origin.x == 2)
        #expect(region.origin.y == 4)
        #expect(region.origin.z == 6)
        #expect(region.size.width == 64)
        #expect(region.size.height == 32)
        #expect(region.size.depth == 8)

        let rawId = fromRaw(generated.MTLResourceID.Companion.shared, id: 0x1234_5678)
        #expect(toRaw(rawId) == 0x1234_5678)
    }

    @Test("Descriptor state mutations persist across exported setters and getters")
    func descriptorStateRoundTrips() {
        let texDesc = generated.MTLTextureDescriptor.Companion.shared.texture2DDescriptorWithPixelFormat(
            pixelFormat: generated.MTLPixelFormat.Companion.shared.RGBA8Unorm,
            width: 128,
            height: 256,
            mipmapped: false
        )
        #expect(texDesc.width == 128)
        #expect(texDesc.height == 256)
        #expect(texDesc.pixelFormat == generated.MTLPixelFormat.Companion.shared.RGBA8Unorm)

        let compileOpts = generated.MTLCompileOptions.Companion.shared.new()
        #expect(compileOpts.fastMathEnabled() == false)
        compileOpts.setFastMathEnabled(fast_math_enabled: true)
        #expect(compileOpts.fastMathEnabled() == true)
    }

    @Test("System Metal device creation and shared buffer allocation work via Swift Export")
    func liveMetalDeviceAndBufferWork() {
        let allDevices = MTLCopyAllDevices()
        guard let device = generated.MTLCreateSystemDefaultDevice() else {
            #expect(allDevices.count() == 0)
            return
        }
        #expect(allDevices.count() >= 1)
        let buffer = device.newBufferWithLength(
            length: 128,
            options: generated.MTLResourceOptions.Companion.shared.StorageModeShared
        )
        #expect(buffer != nil)
        #expect(buffer?.length() == 128)
        #expect(buffer?.allocatedSize() ?? 0 >= 128)
    }
}
