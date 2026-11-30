// port-lint: source generated/MTLComputePass.rs
package io.github.kotlinmania.objc2metal.generated

import io.github.kotlinmania.objc2foundation.NSCopying
import io.github.kotlinmania.objc2foundation.NSObject
import io.github.kotlinmania.objc2foundation.NSObjectProtocol
import io.github.kotlinmania.objc2foundation.NSUInteger

/**
 * [Apple's documentation](https://developer.apple.com/documentation/metal/mtlcomputepasssamplebufferattachmentdescriptor?language=objc)
 */
open class MTLComputePassSampleBufferAttachmentDescriptor :
    NSObject(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLComputePassSampleBufferAttachmentDescriptor

    private var _sampleBufferBacking: MTLCounterSampleBuffer? = null

    open fun sampleBuffer(): MTLCounterSampleBuffer? = _sampleBufferBacking

    open fun setSampleBuffer(sample_buffer: MTLCounterSampleBuffer?) {
        _sampleBufferBacking = sample_buffer
    }

    private var _startOfEncoderSampleIndexBacking: NSUInteger = 0uL

    open fun startOfEncoderSampleIndex(): NSUInteger = _startOfEncoderSampleIndexBacking

    open fun setStartOfEncoderSampleIndex(start_of_encoder_sample_index: NSUInteger) {
        _startOfEncoderSampleIndexBacking = start_of_encoder_sample_index
    }

    private var _endOfEncoderSampleIndexBacking: NSUInteger = 0uL

    open fun endOfEncoderSampleIndex(): NSUInteger = _endOfEncoderSampleIndexBacking

    open fun setEndOfEncoderSampleIndex(end_of_encoder_sample_index: NSUInteger) {
        _endOfEncoderSampleIndexBacking = end_of_encoder_sample_index
    }

    override fun copy(): Any = this

    companion object {
        fun init(): MTLComputePassSampleBufferAttachmentDescriptor = MTLComputePassSampleBufferAttachmentDescriptor()

        fun new(): MTLComputePassSampleBufferAttachmentDescriptor = MTLComputePassSampleBufferAttachmentDescriptor()

        fun default_retained(): MTLComputePassSampleBufferAttachmentDescriptor = new()
    }
}

/**
 * [Apple's documentation](https://developer.apple.com/documentation/metal/mtlcomputepasssamplebufferattachmentdescriptorarray?language=objc)
 */
open class MTLComputePassSampleBufferAttachmentDescriptorArray :
    NSObject(),
    NSObjectProtocol {
    private val _indexedElements: MutableMap<NSUInteger, MTLComputePassSampleBufferAttachmentDescriptor> = mutableMapOf()

    open fun objectAtIndexedSubscript(attachment_index: NSUInteger): MTLComputePassSampleBufferAttachmentDescriptor =
        _indexedElements.getOrPut(attachment_index) { MTLComputePassSampleBufferAttachmentDescriptor() }

    open fun setObject_atIndexedSubscript(
        attachment: MTLComputePassSampleBufferAttachmentDescriptor?,
        attachment_index: NSUInteger,
    ) {
        if (attachment == null) {
            _indexedElements.remove(attachment_index)
        } else {
            _indexedElements[attachment_index] = attachment
        }
    }

    companion object {
        fun init(): MTLComputePassSampleBufferAttachmentDescriptorArray = MTLComputePassSampleBufferAttachmentDescriptorArray()

        fun new(): MTLComputePassSampleBufferAttachmentDescriptorArray = MTLComputePassSampleBufferAttachmentDescriptorArray()
    }
}

/**
 * MTLComputePassDescriptor represents a collection of attachments to be used to create a concrete compute command encoder
 *
 * See also [Apple's documentation](https://developer.apple.com/documentation/metal/mtlcomputepassdescriptor?language=objc)
 */
open class MTLComputePassDescriptor :
    NSObject(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLComputePassDescriptor

    private var _dispatchTypeBacking: MTLDispatchType = MTLDispatchType.Serial

    open fun dispatchType(): MTLDispatchType = _dispatchTypeBacking

    open fun setDispatchType(dispatch_type: MTLDispatchType) {
        _dispatchTypeBacking = dispatch_type
    }

    open fun sampleBufferAttachments(): MTLComputePassSampleBufferAttachmentDescriptorArray =
        MTLComputePassSampleBufferAttachmentDescriptorArray()

    override fun copy(): Any = this

    companion object {
        fun computePassDescriptor(): MTLComputePassDescriptor = MTLComputePassDescriptor()

        fun init(): MTLComputePassDescriptor = MTLComputePassDescriptor()

        fun new(): MTLComputePassDescriptor = MTLComputePassDescriptor()

        fun default_retained(): MTLComputePassDescriptor = new()
    }
}
