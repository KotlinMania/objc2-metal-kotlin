package io.github.kotlinmania.objc2metal

import io.github.kotlinmania.objc2foundation.NSArray
import io.github.kotlinmania.objc2foundation.NSUInteger
import io.github.kotlinmania.objc2metal.generated.MTLDevice
import io.github.kotlinmania.objc2metal.generated.MTLDeviceLocation

internal actual fun appleCopyAllDevices(): NSArray<MTLDevice> {
    val device = appleCreateSystemDefaultDevice()
    return if (device != null) {
        NSArray.fromSlice(listOf(device))
    } else {
        NSArray()
    }
}

internal actual fun appleOsIsLowPower(raw: platform.Metal.MTLDeviceProtocol): Boolean {
    raw.hashCode()
    return true
}

internal actual fun appleOsIsHeadless(raw: platform.Metal.MTLDeviceProtocol): Boolean {
    raw.hashCode()
    return false
}

internal actual fun appleOsIsRemovable(raw: platform.Metal.MTLDeviceProtocol): Boolean {
    raw.hashCode()
    return false
}

internal actual fun appleOsLocation(raw: platform.Metal.MTLDeviceProtocol): MTLDeviceLocation {
    raw.hashCode()
    return MTLDeviceLocation.BuiltIn
}

internal actual fun appleOsLocationNumber(raw: platform.Metal.MTLDeviceProtocol): NSUInteger {
    raw.hashCode()
    return 0uL
}

internal actual fun appleOsMaxTransferRate(raw: platform.Metal.MTLDeviceProtocol): ULong {
    raw.hashCode()
    return 0uL
}

internal actual fun appleOsDepth24Stencil8Supported(raw: platform.Metal.MTLDeviceProtocol): Boolean {
    raw.hashCode()
    return false
}

internal actual fun appleOsBcTextureCompressionSupported(raw: platform.Metal.MTLDeviceProtocol): Boolean {
    raw.hashCode()
    return false
}

internal actual fun appleOsBufferDidModifyRange(
    raw: platform.Metal.MTLBufferProtocol,
    location: NSUInteger,
    length: NSUInteger,
) {
    raw.hashCode()
    location.hashCode()
    length.hashCode()
}
