// port-lint: source generated/MTLSampler.rs
package io.github.kotlinmania.objc2metal.generated

import io.github.kotlinmania.objc2foundation.NSCopying
import io.github.kotlinmania.objc2foundation.NSObject
import io.github.kotlinmania.objc2foundation.NSObjectProtocol
import io.github.kotlinmania.objc2foundation.NSString
import io.github.kotlinmania.objc2foundation.NSUInteger

/**
 * Filter options for minification and magnification.
 */
data class MTLSamplerMinMagFilter(
    val rawValue: NSUInteger = 0uL,
) {
    companion object {
        val Nearest = MTLSamplerMinMagFilter(0uL)
        val Linear = MTLSamplerMinMagFilter(1uL)

        const val ENCODING: String = "Q"
        const val ENCODING_REF: String = "^Q"
    }
}

/**
 * Filter options for mipmaps.
 */
data class MTLSamplerMipFilter(
    val rawValue: NSUInteger = 0uL,
) {
    companion object {
        val NotMipmapped = MTLSamplerMipFilter(0uL)
        val Nearest = MTLSamplerMipFilter(1uL)
        val Linear = MTLSamplerMipFilter(2uL)

        const val ENCODING: String = "Q"
        const val ENCODING_REF: String = "^Q"
    }
}

/**
 * Options for wrap mode.
 */
data class MTLSamplerAddressMode(
    val rawValue: NSUInteger = 0uL,
) {
    companion object {
        val ClampToEdge = MTLSamplerAddressMode(0uL)
        val MirrorClampToEdge = MTLSamplerAddressMode(1uL)
        val Repeat = MTLSamplerAddressMode(2uL)
        val MirrorRepeat = MTLSamplerAddressMode(3uL)
        val ClampToZero = MTLSamplerAddressMode(4uL)
        val ClampToBorderColor = MTLSamplerAddressMode(5uL)

        const val ENCODING: String = "Q"
        const val ENCODING_REF: String = "^Q"
    }
}

/**
 * Options for border color.
 */
data class MTLSamplerBorderColor(
    val rawValue: NSUInteger = 0uL,
) {
    companion object {
        val TransparentBlack = MTLSamplerBorderColor(0uL)
        val OpaqueBlack = MTLSamplerBorderColor(1uL)
        val OpaqueWhite = MTLSamplerBorderColor(2uL)

        const val ENCODING: String = "Q"
        const val ENCODING_REF: String = "^Q"
    }
}

/**
 * Descriptor for creating sampler states.
 */
open class MTLSamplerDescriptor :
    NSObject(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLSamplerDescriptor

    private var _minFilterBacking: MTLSamplerMinMagFilter = MTLSamplerMinMagFilter.Nearest

    open fun minFilter(): MTLSamplerMinMagFilter = _minFilterBacking

    open fun setMinFilter(min_filter: MTLSamplerMinMagFilter) {
        _minFilterBacking = min_filter
    }

    private var _magFilterBacking: MTLSamplerMinMagFilter = MTLSamplerMinMagFilter.Nearest

    open fun magFilter(): MTLSamplerMinMagFilter = _magFilterBacking

    open fun setMagFilter(mag_filter: MTLSamplerMinMagFilter) {
        _magFilterBacking = mag_filter
    }

    private var _mipFilterBacking: MTLSamplerMipFilter = MTLSamplerMipFilter.NotMipmapped

    open fun mipFilter(): MTLSamplerMipFilter = _mipFilterBacking

    open fun setMipFilter(mip_filter: MTLSamplerMipFilter) {
        _mipFilterBacking = mip_filter
    }

    private var _maxAnisotropyBacking: NSUInteger = 1uL

    open fun maxAnisotropy(): NSUInteger = _maxAnisotropyBacking

    open fun setMaxAnisotropy(max_anisotropy: NSUInteger) {
        _maxAnisotropyBacking = max_anisotropy
    }

    private var _sAddressModeBacking: MTLSamplerAddressMode = MTLSamplerAddressMode.ClampToEdge

    open fun sAddressMode(): MTLSamplerAddressMode = _sAddressModeBacking

    open fun setSAddressMode(s_address_mode: MTLSamplerAddressMode) {
        _sAddressModeBacking = s_address_mode
    }

    private var _tAddressModeBacking: MTLSamplerAddressMode = MTLSamplerAddressMode.ClampToEdge

    open fun tAddressMode(): MTLSamplerAddressMode = _tAddressModeBacking

    open fun setTAddressMode(t_address_mode: MTLSamplerAddressMode) {
        _tAddressModeBacking = t_address_mode
    }

    private var _rAddressModeBacking: MTLSamplerAddressMode = MTLSamplerAddressMode.ClampToEdge

    open fun rAddressMode(): MTLSamplerAddressMode = _rAddressModeBacking

    open fun setRAddressMode(r_address_mode: MTLSamplerAddressMode) {
        _rAddressModeBacking = r_address_mode
    }

    private var _borderColorBacking: MTLSamplerBorderColor = MTLSamplerBorderColor.TransparentBlack

    open fun borderColor(): MTLSamplerBorderColor = _borderColorBacking

    open fun setBorderColor(border_color: MTLSamplerBorderColor) {
        _borderColorBacking = border_color
    }

    private var _normalizedCoordinatesBacking: Boolean = true

    open fun normalizedCoordinates(): Boolean = _normalizedCoordinatesBacking

    open fun setNormalizedCoordinates(normalized_coordinates: Boolean) {
        _normalizedCoordinatesBacking = normalized_coordinates
    }

    private var _lodMinClampBacking: Float = 0.0f

    open fun lodMinClamp(): Float = _lodMinClampBacking

    open fun setLodMinClamp(lod_min_clamp: Float) {
        _lodMinClampBacking = lod_min_clamp
    }

    private var _lodMaxClampBacking: Float = Float.MAX_VALUE

    open fun lodMaxClamp(): Float = _lodMaxClampBacking

    open fun setLodMaxClamp(lod_max_clamp: Float) {
        _lodMaxClampBacking = lod_max_clamp
    }

    private var _lodAverageBacking: Boolean = false

    open fun lodAverage(): Boolean = _lodAverageBacking

    open fun setLodAverage(lod_average: Boolean) {
        _lodAverageBacking = lod_average
    }

    private var _compareFunctionBacking: MTLCompareFunction = MTLCompareFunction.Never

    open fun compareFunction(): MTLCompareFunction = _compareFunctionBacking

    open fun setCompareFunction(compare_function: MTLCompareFunction) {
        _compareFunctionBacking = compare_function
    }

    private var _supportArgumentBuffersBacking: Boolean = false

    open fun supportArgumentBuffers(): Boolean = _supportArgumentBuffersBacking

    open fun setSupportArgumentBuffers(support_argument_buffers: Boolean) {
        _supportArgumentBuffersBacking = support_argument_buffers
    }

    private var _labelBacking: NSString? = null

    open fun label(): NSString? = _labelBacking

    open fun setLabel(label: NSString?) {
        _labelBacking = label
    }

    override fun copy(): Any = this

    companion object {
        fun init(): MTLSamplerDescriptor = MTLSamplerDescriptor()

        fun new(): MTLSamplerDescriptor = MTLSamplerDescriptor()

        fun default_retained(): MTLSamplerDescriptor = new()
    }
}

/**
 * An immutable collection of sampler state.
 */
interface MTLSamplerState : NSObjectProtocol {
    fun label(): NSString?

    fun device(): MTLDevice

    fun gpuResourceID(): MTLResourceID
}
