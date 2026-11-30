// port-lint: source generated/MTLBlitPass.rs
package io.github.kotlinmania.objc2metal.generated

import io.github.kotlinmania.objc2foundation.NSCopying
import io.github.kotlinmania.objc2foundation.NSObject
import io.github.kotlinmania.objc2foundation.NSObjectProtocol
import io.github.kotlinmania.objc2foundation.NSUInteger

/**
 * [Apple's documentation](https://developer.apple.com/documentation/metal/mtlblitpasssamplebufferattachmentdescriptor?language=objc)
 */
open class MTLBlitPassSampleBufferAttachmentDescriptor :
    NSObject(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLBlitPassSampleBufferAttachmentDescriptor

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
        fun init(): MTLBlitPassSampleBufferAttachmentDescriptor = MTLBlitPassSampleBufferAttachmentDescriptor()

        fun new(): MTLBlitPassSampleBufferAttachmentDescriptor = MTLBlitPassSampleBufferAttachmentDescriptor()

        fun default_retained(): MTLBlitPassSampleBufferAttachmentDescriptor = new()
    }
}

/**
 * [Apple's documentation](https://developer.apple.com/documentation/metal/mtlblitpasssamplebufferattachmentdescriptorarray?language=objc)
 */
open class MTLBlitPassSampleBufferAttachmentDescriptorArray :
    NSObject(),
    NSObjectProtocol {
    private val _indexedElements: MutableMap<NSUInteger, MTLBlitPassSampleBufferAttachmentDescriptor> = mutableMapOf()

    open fun objectAtIndexedSubscript(attachment_index: NSUInteger): MTLBlitPassSampleBufferAttachmentDescriptor =
        _indexedElements.getOrPut(attachment_index) { MTLBlitPassSampleBufferAttachmentDescriptor() }

    open fun setObject_atIndexedSubscript(
        attachment: MTLBlitPassSampleBufferAttachmentDescriptor?,
        attachment_index: NSUInteger,
    ) {
        if (attachment == null) {
            _indexedElements.remove(attachment_index)
        } else {
            _indexedElements[attachment_index] = attachment
        }
    }

    companion object {
        fun init(): MTLBlitPassSampleBufferAttachmentDescriptorArray = MTLBlitPassSampleBufferAttachmentDescriptorArray()

        fun new(): MTLBlitPassSampleBufferAttachmentDescriptorArray = MTLBlitPassSampleBufferAttachmentDescriptorArray()
    }
}

/**
 * MTLBlitPassDescriptor represents a collection of attachments to be used to create a concrete blit command encoder
 *
 * See also [Apple's documentation](https://developer.apple.com/documentation/metal/mtlblitpassdescriptor?language=objc)
 */
open class MTLBlitPassDescriptor :
    NSObject(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLBlitPassDescriptor

    open fun sampleBufferAttachments(): MTLBlitPassSampleBufferAttachmentDescriptorArray =
        MTLBlitPassSampleBufferAttachmentDescriptorArray()

    override fun copy(): Any = this

    companion object {
        fun blitPassDescriptor(): MTLBlitPassDescriptor = MTLBlitPassDescriptor()

        fun init(): MTLBlitPassDescriptor = MTLBlitPassDescriptor()

        fun new(): MTLBlitPassDescriptor = MTLBlitPassDescriptor()

        fun default_retained(): MTLBlitPassDescriptor = new()
    }
}
