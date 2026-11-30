@file:OptIn(kotlinx.cinterop.ExperimentalForeignApi::class)

package io.github.kotlinmania.objc2metal

import io.github.kotlinmania.objc2foundation.NSArray
import io.github.kotlinmania.objc2foundation.NSUInteger
import io.github.kotlinmania.objc2metal.generated.MTLDevice
import io.github.kotlinmania.objc2metal.generated.MTLDeviceLocation
import platform.Foundation.NSMakeRange

internal actual fun appleCopyAllDevices(): NSArray<MTLDevice> {
    val rawDevices = platform.Metal.MTLCopyAllDevices()
    val mapped =
        rawDevices.mapNotNull { item ->
            (item as? platform.Metal.MTLDeviceProtocol)?.let(::AppleMTLDevice)
        }
    return NSArray.fromSlice(mapped)
}

internal actual fun appleOsIsLowPower(raw: platform.Metal.MTLDeviceProtocol): Boolean = raw.lowPower

internal actual fun appleOsIsHeadless(raw: platform.Metal.MTLDeviceProtocol): Boolean = raw.headless

internal actual fun appleOsIsRemovable(raw: platform.Metal.MTLDeviceProtocol): Boolean = raw.removable

internal actual fun appleOsLocation(raw: platform.Metal.MTLDeviceProtocol): MTLDeviceLocation =
    MTLDeviceLocation(raw.location)

internal actual fun appleOsLocationNumber(raw: platform.Metal.MTLDeviceProtocol): NSUInteger =
    raw.locationNumber

internal actual fun appleOsMaxTransferRate(raw: platform.Metal.MTLDeviceProtocol): ULong =
    raw.maxTransferRate

internal actual fun appleOsDepth24Stencil8Supported(raw: platform.Metal.MTLDeviceProtocol): Boolean =
    raw.depth24Stencil8PixelFormatSupported

internal actual fun appleOsBcTextureCompressionSupported(raw: platform.Metal.MTLDeviceProtocol): Boolean =
    raw.supportsBCTextureCompression

internal actual fun appleOsBufferDidModifyRange(
    raw: platform.Metal.MTLBufferProtocol,
    location: NSUInteger,
    length: NSUInteger,
) {
    raw.didModifyRange(NSMakeRange(location, length))
}
