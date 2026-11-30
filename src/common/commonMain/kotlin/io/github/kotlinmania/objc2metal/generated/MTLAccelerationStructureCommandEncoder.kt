// port-lint: source generated/MTLAccelerationStructureCommandEncoder.rs
package io.github.kotlinmania.objc2metal.generated

import io.github.kotlinmania.objc2foundation.NSCopying
import io.github.kotlinmania.objc2foundation.NSObject
import io.github.kotlinmania.objc2foundation.NSObjectProtocol
import io.github.kotlinmania.objc2foundation.NSUInteger

/**
 * Controls the acceleration structure refit operation.
 */
data class MTLAccelerationStructureRefitOptions(
    val rawValue: NSUInteger = 0uL,
) {
    companion object {
        val VertexData = MTLAccelerationStructureRefitOptions(1uL shl 0)
        val PerPrimitiveData = MTLAccelerationStructureRefitOptions(1uL shl 1)

        const val ENCODING: String = "Q"
        const val ENCODING_REF: String = "^Q"
    }
}

/**
 * Attachment descriptor for sample buffer in acceleration structure pass.
 */
open class MTLAccelerationStructurePassSampleBufferAttachmentDescriptor :
    NSObject(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLAccelerationStructurePassSampleBufferAttachmentDescriptor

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
        fun init(): MTLAccelerationStructurePassSampleBufferAttachmentDescriptor =
            MTLAccelerationStructurePassSampleBufferAttachmentDescriptor()

        fun new(): MTLAccelerationStructurePassSampleBufferAttachmentDescriptor =
            MTLAccelerationStructurePassSampleBufferAttachmentDescriptor()
    }
}

/**
 * Array of sample buffer attachment descriptors for acceleration structure pass.
 */
open class MTLAccelerationStructurePassSampleBufferAttachmentDescriptorArray :
    NSObject(),
    NSObjectProtocol {
    private val _indexedElements: MutableMap<NSUInteger, MTLAccelerationStructurePassSampleBufferAttachmentDescriptor> = mutableMapOf()

    open fun objectAtIndexedSubscript(attachment_index: NSUInteger): MTLAccelerationStructurePassSampleBufferAttachmentDescriptor =
        _indexedElements.getOrPut(attachment_index) { MTLAccelerationStructurePassSampleBufferAttachmentDescriptor() }

    open fun setObject_atIndexedSubscript(
        attachment: MTLAccelerationStructurePassSampleBufferAttachmentDescriptor?,
        attachment_index: NSUInteger,
    ) {
        if (attachment == null) {
            _indexedElements.remove(attachment_index)
        } else {
            _indexedElements[attachment_index] = attachment
        }
    }

    companion object {
        fun init(): MTLAccelerationStructurePassSampleBufferAttachmentDescriptorArray =
            MTLAccelerationStructurePassSampleBufferAttachmentDescriptorArray()

        fun new(): MTLAccelerationStructurePassSampleBufferAttachmentDescriptorArray =
            MTLAccelerationStructurePassSampleBufferAttachmentDescriptorArray()
    }
}

/**
 * Descriptor for an acceleration structure pass.
 */
open class MTLAccelerationStructurePassDescriptor :
    NSObject(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLAccelerationStructurePassDescriptor

    open fun sampleBufferAttachments(): MTLAccelerationStructurePassSampleBufferAttachmentDescriptorArray =
        MTLAccelerationStructurePassSampleBufferAttachmentDescriptorArray()

    override fun copy(): Any = this

    companion object {
        fun accelerationStructurePassDescriptor(): MTLAccelerationStructurePassDescriptor =
            MTLAccelerationStructurePassDescriptor()

        fun init(): MTLAccelerationStructurePassDescriptor = MTLAccelerationStructurePassDescriptor()

        fun new(): MTLAccelerationStructurePassDescriptor = MTLAccelerationStructurePassDescriptor()
    }
}

/**
 * Command encoder for acceleration structure builds and refits.
 */
interface MTLAccelerationStructureCommandEncoder : MTLCommandEncoder
