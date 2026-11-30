// port-lint: source generated/MTLResourceStatePass.rs
package io.github.kotlinmania.objc2metal.generated

import io.github.kotlinmania.objc2foundation.NSCopying
import io.github.kotlinmania.objc2foundation.NSObject
import io.github.kotlinmania.objc2foundation.NSObjectProtocol
import io.github.kotlinmania.objc2foundation.NSUInteger

/**
 * [Apple's documentation](https://developer.apple.com/documentation/metal/mtlresourcestatepasssamplebufferattachmentdescriptor?language=objc)
 */
open class MTLResourceStatePassSampleBufferAttachmentDescriptor :
    NSObject(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLResourceStatePassSampleBufferAttachmentDescriptor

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
        fun init(): MTLResourceStatePassSampleBufferAttachmentDescriptor = MTLResourceStatePassSampleBufferAttachmentDescriptor()

        fun new(): MTLResourceStatePassSampleBufferAttachmentDescriptor = MTLResourceStatePassSampleBufferAttachmentDescriptor()

        fun default_retained(): MTLResourceStatePassSampleBufferAttachmentDescriptor = new()
    }
}

/**
 * [Apple's documentation](https://developer.apple.com/documentation/metal/mtlresourcestatepasssamplebufferattachmentdescriptorarray?language=objc)
 */
open class MTLResourceStatePassSampleBufferAttachmentDescriptorArray :
    NSObject(),
    NSObjectProtocol {
    private val _indexedElements: MutableMap<NSUInteger, MTLResourceStatePassSampleBufferAttachmentDescriptor> = mutableMapOf()

    open fun objectAtIndexedSubscript(attachment_index: NSUInteger): MTLResourceStatePassSampleBufferAttachmentDescriptor =
        _indexedElements.getOrPut(attachment_index) { MTLResourceStatePassSampleBufferAttachmentDescriptor() }

    open fun setObject_atIndexedSubscript(
        attachment: MTLResourceStatePassSampleBufferAttachmentDescriptor?,
        attachment_index: NSUInteger,
    ) {
        if (attachment == null) {
            _indexedElements.remove(attachment_index)
        } else {
            _indexedElements[attachment_index] = attachment
        }
    }

    companion object {
        fun init(): MTLResourceStatePassSampleBufferAttachmentDescriptorArray = MTLResourceStatePassSampleBufferAttachmentDescriptorArray()

        fun new(): MTLResourceStatePassSampleBufferAttachmentDescriptorArray = MTLResourceStatePassSampleBufferAttachmentDescriptorArray()
    }
}

/**
 * MTLResourceStatePassDescriptor represents a collection of attachments to be used to create a concrete resourceState command encoder
 *
 * See also [Apple's documentation](https://developer.apple.com/documentation/metal/mtlresourcestatepassdescriptor?language=objc)
 */
open class MTLResourceStatePassDescriptor :
    NSObject(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLResourceStatePassDescriptor

    open fun sampleBufferAttachments(): MTLResourceStatePassSampleBufferAttachmentDescriptorArray =
        MTLResourceStatePassSampleBufferAttachmentDescriptorArray()

    override fun copy(): Any = this

    companion object {
        fun resourceStatePassDescriptor(): MTLResourceStatePassDescriptor = MTLResourceStatePassDescriptor()

        fun init(): MTLResourceStatePassDescriptor = MTLResourceStatePassDescriptor()

        fun new(): MTLResourceStatePassDescriptor = MTLResourceStatePassDescriptor()

        fun default_retained(): MTLResourceStatePassDescriptor = new()
    }
}
