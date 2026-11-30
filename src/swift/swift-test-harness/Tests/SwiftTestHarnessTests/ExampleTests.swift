import Testing
import Objc2Metal

@Suite("Objc2Metal Module Smoke Tests")
struct Objc2MetalModuleSmokeTests {
    @Test("MTLPackedFloat3 and encoding constants round-trip across Swift Export")
    func packedFloat3AndConstantsExportCleanly() {
        let vec = MTLPackedFloat3(x: 1.5, y: -2.25, z: 4.0)
        #expect(vec.x == 1.5)
        #expect(vec.y == -2.25)
        #expect(vec.z == 4.0)
        let cloned = vec.clone()
        #expect(cloned == vec)
        #expect(MTLPackedFloat3.Companion.shared.ENCODING == "{_MTLPackedFloat3=(?={?=fff}[3f])}")
        #expect(MTLCounterErrorValue == UInt64.max)
    }
}
