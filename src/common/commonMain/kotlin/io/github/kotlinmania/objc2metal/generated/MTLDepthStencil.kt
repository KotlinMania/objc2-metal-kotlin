// port-lint: source generated/MTLDepthStencil.rs
package io.github.kotlinmania.objc2metal.generated

import io.github.kotlinmania.objc2foundation.NSCopying
import io.github.kotlinmania.objc2foundation.NSObject
import io.github.kotlinmania.objc2foundation.NSObjectProtocol
import io.github.kotlinmania.objc2foundation.NSString
import io.github.kotlinmania.objc2foundation.NSUInteger

/**
 * Compare function for depth and stencil tests.
 */
data class MTLCompareFunction(
    val rawValue: NSUInteger = 0uL,
) {
    companion object {
        val Never = MTLCompareFunction(0uL)
        val Less = MTLCompareFunction(1uL)
        val Equal = MTLCompareFunction(2uL)
        val LessEqual = MTLCompareFunction(3uL)
        val Greater = MTLCompareFunction(4uL)
        val NotEqual = MTLCompareFunction(5uL)
        val GreaterEqual = MTLCompareFunction(6uL)
        val Always = MTLCompareFunction(7uL)

        const val ENCODING: String = "Q"
        const val ENCODING_REF: String = "^Q"
    }
}

/**
 * Stencil operation to perform when tests pass or fail.
 */
data class MTLStencilOperation(
    val rawValue: NSUInteger = 0uL,
) {
    companion object {
        val Keep = MTLStencilOperation(0uL)
        val Zero = MTLStencilOperation(1uL)
        val Replace = MTLStencilOperation(2uL)
        val IncrementClamp = MTLStencilOperation(3uL)
        val DecrementClamp = MTLStencilOperation(4uL)
        val Invert = MTLStencilOperation(5uL)
        val IncrementWrap = MTLStencilOperation(6uL)
        val DecrementWrap = MTLStencilOperation(7uL)

        const val ENCODING: String = "Q"
        const val ENCODING_REF: String = "^Q"
    }
}

/**
 * Stencil descriptor for depth/stencil state.
 */
open class MTLStencilDescriptor :
    NSObject(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLStencilDescriptor

    private var _stencilCompareFunctionBacking: MTLCompareFunction = MTLCompareFunction.Always

    open fun stencilCompareFunction(): MTLCompareFunction = _stencilCompareFunctionBacking

    open fun setStencilCompareFunction(stencil_compare_function: MTLCompareFunction) {
        _stencilCompareFunctionBacking = stencil_compare_function
    }

    private var _stencilFailureOperationBacking: MTLStencilOperation = MTLStencilOperation.Keep

    open fun stencilFailureOperation(): MTLStencilOperation = _stencilFailureOperationBacking

    open fun setStencilFailureOperation(stencil_failure_operation: MTLStencilOperation) {
        _stencilFailureOperationBacking = stencil_failure_operation
    }

    private var _depthFailureOperationBacking: MTLStencilOperation = MTLStencilOperation.Keep

    open fun depthFailureOperation(): MTLStencilOperation = _depthFailureOperationBacking

    open fun setDepthFailureOperation(depth_failure_operation: MTLStencilOperation) {
        _depthFailureOperationBacking = depth_failure_operation
    }

    private var _depthStencilPassOperationBacking: MTLStencilOperation = MTLStencilOperation.Keep

    open fun depthStencilPassOperation(): MTLStencilOperation = _depthStencilPassOperationBacking

    open fun setDepthStencilPassOperation(depth_stencil_pass_operation: MTLStencilOperation) {
        _depthStencilPassOperationBacking = depth_stencil_pass_operation
    }

    private var _readMaskBacking: UInt = 0u

    open fun readMask(): UInt = _readMaskBacking

    open fun setReadMask(read_mask: UInt) {
        _readMaskBacking = read_mask
    }

    private var _writeMaskBacking: UInt = 0u

    open fun writeMask(): UInt = _writeMaskBacking

    open fun setWriteMask(write_mask: UInt) {
        _writeMaskBacking = write_mask
    }

    override fun copy(): Any = this

    companion object {
        fun init(): MTLStencilDescriptor = MTLStencilDescriptor()

        fun new(): MTLStencilDescriptor = MTLStencilDescriptor()
    }
}

/**
 * Descriptor for depth/stencil state.
 */
open class MTLDepthStencilDescriptor :
    NSObject(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLDepthStencilDescriptor

    private var _depthCompareFunctionBacking: MTLCompareFunction = MTLCompareFunction.Always

    open fun depthCompareFunction(): MTLCompareFunction = _depthCompareFunctionBacking

    open fun setDepthCompareFunction(depth_compare_function: MTLCompareFunction) {
        _depthCompareFunctionBacking = depth_compare_function
    }

    private var _isDepthWriteEnabledBacking: Boolean = false

    open fun isDepthWriteEnabled(): Boolean = _isDepthWriteEnabledBacking

    open fun setDepthWriteEnabled(depth_write_enabled: Boolean) {
        _isDepthWriteEnabledBacking = depth_write_enabled
    }

    private var _frontFaceStencilBacking: MTLStencilDescriptor = MTLStencilDescriptor()

    open fun frontFaceStencil(): MTLStencilDescriptor = _frontFaceStencilBacking

    open fun setFrontFaceStencil(front_face_stencil: MTLStencilDescriptor?) {
        _frontFaceStencilBacking = front_face_stencil ?: MTLStencilDescriptor()
    }

    private var _backFaceStencilBacking: MTLStencilDescriptor = MTLStencilDescriptor()

    open fun backFaceStencil(): MTLStencilDescriptor = _backFaceStencilBacking

    open fun setBackFaceStencil(back_face_stencil: MTLStencilDescriptor?) {
        _backFaceStencilBacking = back_face_stencil ?: MTLStencilDescriptor()
    }

    private var _labelBacking: NSString? = null

    open fun label(): NSString? = _labelBacking

    open fun setLabel(label: NSString?) {
        _labelBacking = label
    }

    override fun copy(): Any = this

    companion object {
        fun init(): MTLDepthStencilDescriptor = MTLDepthStencilDescriptor()

        fun new(): MTLDepthStencilDescriptor = MTLDepthStencilDescriptor()
    }
}

/**
 * Depth and stencil state object.
 */
interface MTLDepthStencilState : NSObjectProtocol {
    fun label(): NSString?

    fun device(): MTLDevice
}
