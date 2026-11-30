// port-lint: source generated/MTLAccelerationStructure.rs
package io.github.kotlinmania.objc2metal.generated

import io.github.kotlinmania.objc2foundation.NSArray
import io.github.kotlinmania.objc2foundation.NSCopying
import io.github.kotlinmania.objc2foundation.NSInteger
import io.github.kotlinmania.objc2foundation.NSObject
import io.github.kotlinmania.objc2foundation.NSObjectProtocol
import io.github.kotlinmania.objc2foundation.NSString
import io.github.kotlinmania.objc2foundation.NSUInteger

/**
 * Options for acceleration structure usage.
 */
data class MTLAccelerationStructureUsage(
    val rawValue: NSUInteger = 0uL,
) {
    companion object {
        val None = MTLAccelerationStructureUsage(0uL)
        val Refit = MTLAccelerationStructureUsage(1uL shl 0)
        val PreferFastBuild = MTLAccelerationStructureUsage(1uL shl 1)
        val ExtendedLimits = MTLAccelerationStructureUsage(1uL shl 2)
        const val ENCODING: String = "Q"
        const val ENCODING_REF: String = "^Q"
    }
}

/**
 * Options for acceleration structure instances.
 */
data class MTLAccelerationStructureInstanceOptions(
    val rawValue: UInt = 0u,
) {
    companion object {
        val None = MTLAccelerationStructureInstanceOptions(0u)
        val DisableTriangleCulling = MTLAccelerationStructureInstanceOptions(1u shl 0)
        val TriangleFrontFacingWindingCounterClockwise = MTLAccelerationStructureInstanceOptions(1u shl 1)
        val Opaque = MTLAccelerationStructureInstanceOptions(1u shl 2)
        val NonOpaque = MTLAccelerationStructureInstanceOptions(1u shl 3)
        const val ENCODING: String = "I"
        const val ENCODING_REF: String = "^I"
    }
}

/**
 * Matrix layout for transformation matrices.
 */
data class MTLMatrixLayout(
    val rawValue: NSInteger = 0L,
) {
    companion object {
        val ColumnMajor = MTLMatrixLayout(0L)
        val RowMajor = MTLMatrixLayout(1L)
        const val ENCODING: String = "q"
        const val ENCODING_REF: String = "^q"
    }
}

/**
 * Motion border modes.
 */
data class MTLMotionBorderMode(
    val rawValue: UInt = 0u,
) {
    companion object {
        val Clamp = MTLMotionBorderMode(0u)
        val Vanish = MTLMotionBorderMode(1u)
        const val ENCODING: String = "I"
        const val ENCODING_REF: String = "^I"
    }
}

/**
 * Curve types.
 */
data class MTLCurveType(
    val rawValue: NSInteger = 0L,
) {
    companion object {
        val Round = MTLCurveType(0L)
        val Flat = MTLCurveType(1L)
        const val ENCODING: String = "q"
        const val ENCODING_REF: String = "^q"
    }
}

/**
 * Basis function for curves.
 */
data class MTLCurveBasis(
    val rawValue: NSInteger = 0L,
) {
    companion object {
        val BSpline = MTLCurveBasis(0L)
        val CatmullRom = MTLCurveBasis(1L)
        val Linear = MTLCurveBasis(2L)
        val Bezier = MTLCurveBasis(3L)
        const val ENCODING: String = "q"
        const val ENCODING_REF: String = "^q"
    }
}

/**
 * Type of curve end caps.
 */
data class MTLCurveEndCaps(
    val rawValue: NSInteger = 0L,
) {
    companion object {
        val None = MTLCurveEndCaps(0L)
        val Disk = MTLCurveEndCaps(1L)
        val Sphere = MTLCurveEndCaps(2L)
        const val ENCODING: String = "q"
        const val ENCODING_REF: String = "^q"
    }
}

/**
 * Default instance descriptor for acceleration structures.
 */
data class MTLAccelerationStructureInstanceDescriptor(
    val transformationMatrix: MTLPackedFloat4x3 = MTLPackedFloat4x3(),
    val options: MTLAccelerationStructureInstanceOptions = MTLAccelerationStructureInstanceOptions(),
    val mask: UInt = 0u,
    val intersectionFunctionTableOffset: UInt = 0u,
    val accelerationStructureIndex: UInt = 0u,
) {
    companion object {
        const val ENCODING: String = "{?=I}"
        const val ENCODING_REF: String = "^{?=I}"
    }
}

/**
 * User-ID instance descriptor for acceleration structures.
 */
data class MTLAccelerationStructureUserIDInstanceDescriptor(
    val transformationMatrix: MTLPackedFloat4x3 = MTLPackedFloat4x3(),
    val options: MTLAccelerationStructureInstanceOptions = MTLAccelerationStructureInstanceOptions(),
    val mask: UInt = 0u,
    val intersectionFunctionTableOffset: UInt = 0u,
    val accelerationStructureIndex: UInt = 0u,
    val userID: UInt = 0u,
) {
    companion object {
        const val ENCODING: String = "{?=I}"
        const val ENCODING_REF: String = "^{?=I}"
    }
}

/**
 * Types of acceleration structure instance descriptors.
 */
data class MTLAccelerationStructureInstanceDescriptorType(
    val rawValue: NSUInteger = 0uL,
) {
    companion object {
        val Default = MTLAccelerationStructureInstanceDescriptorType(0uL)
        val UserID = MTLAccelerationStructureInstanceDescriptorType(1uL)
        val Motion = MTLAccelerationStructureInstanceDescriptorType(2uL)
        val Indirect = MTLAccelerationStructureInstanceDescriptorType(3uL)
        val IndirectMotion = MTLAccelerationStructureInstanceDescriptorType(4uL)
        const val ENCODING: String = "Q"
        const val ENCODING_REF: String = "^Q"
    }
}

/**
 * Motion instance descriptor for acceleration structures.
 */
data class MTLAccelerationStructureMotionInstanceDescriptor(
    val options: MTLAccelerationStructureInstanceOptions = MTLAccelerationStructureInstanceOptions(),
    val mask: UInt = 0u,
    val intersectionFunctionTableOffset: UInt = 0u,
    val accelerationStructureIndex: UInt = 0u,
    val userID: UInt = 0u,
    val motionTransformsStartIndex: UInt = 0u,
    val motionTransformsCount: UInt = 0u,
    val motionStartBorderMode: MTLMotionBorderMode = MTLMotionBorderMode.Clamp,
    val motionEndBorderMode: MTLMotionBorderMode = MTLMotionBorderMode.Clamp,
    val motionStartTime: Float = 0.0f,
    val motionEndTime: Float = 0.0f,
) {
    companion object {
        const val ENCODING: String = "{?=I}"
        const val ENCODING_REF: String = "^{?=I}"
    }
}

/**
 * Indirect acceleration structure instance descriptor.
 */
data class MTLIndirectAccelerationStructureInstanceDescriptor(
    val transformationMatrix: MTLPackedFloat4x3 = MTLPackedFloat4x3(),
    val options: MTLAccelerationStructureInstanceOptions = MTLAccelerationStructureInstanceOptions(),
    val mask: UInt = 0u,
    val intersectionFunctionTableOffset: UInt = 0u,
    val userID: UInt = 0u,
    val accelerationStructureID: MTLResourceID = MTLResourceID(),
) {
    companion object {
        const val ENCODING: String = "{?=I}"
        const val ENCODING_REF: String = "^{?=I}"
    }
}

/**
 * Indirect motion acceleration structure instance descriptor.
 */
data class MTLIndirectAccelerationStructureMotionInstanceDescriptor(
    val options: MTLAccelerationStructureInstanceOptions = MTLAccelerationStructureInstanceOptions(),
    val mask: UInt = 0u,
    val intersectionFunctionTableOffset: UInt = 0u,
    val userID: UInt = 0u,
    val accelerationStructureID: MTLResourceID = MTLResourceID(),
    val motionTransformsStartIndex: UInt = 0u,
    val motionTransformsCount: UInt = 0u,
    val motionStartBorderMode: MTLMotionBorderMode = MTLMotionBorderMode.Clamp,
    val motionEndBorderMode: MTLMotionBorderMode = MTLMotionBorderMode.Clamp,
    val motionStartTime: Float = 0.0f,
    val motionEndTime: Float = 0.0f,
) {
    companion object {
        const val ENCODING: String = "{?=I}"
        const val ENCODING_REF: String = "^{?=I}"
    }
}

/**
 * Transform types for motion blur.
 */
data class MTLTransformType(
    val rawValue: NSInteger = 0L,
) {
    companion object {
        val PackedFloat4x3 = MTLTransformType(0L)
        val Component = MTLTransformType(1L)
        const val ENCODING: String = "q"
        const val ENCODING_REF: String = "^q"
    }
}

/**
 * Base class for acceleration structure descriptors.
 */
open class MTLAccelerationStructureDescriptor :
    NSObject(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLAccelerationStructureDescriptor

    private var _usageBacking: MTLAccelerationStructureUsage = MTLAccelerationStructureUsage.None

    open fun usage(): MTLAccelerationStructureUsage = _usageBacking

    open fun setUsage(usage: MTLAccelerationStructureUsage) {
        _usageBacking = usage
    }

    override fun copy(): Any = this

    companion object {
        fun init(): MTLAccelerationStructureDescriptor = MTLAccelerationStructureDescriptor()

        fun new(): MTLAccelerationStructureDescriptor = MTLAccelerationStructureDescriptor()
    }
}

/**
 * Base class for all geometry descriptors.
 */
open class MTLAccelerationStructureGeometryDescriptor :
    NSObject(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLAccelerationStructureGeometryDescriptor

    private var _intersectionFunctionTableOffsetBacking: NSUInteger = 0uL

    open fun intersectionFunctionTableOffset(): NSUInteger = _intersectionFunctionTableOffsetBacking

    open fun setIntersectionFunctionTableOffset(intersection_function_table_offset: NSUInteger) {
        _intersectionFunctionTableOffsetBacking = intersection_function_table_offset
    }

    private var _opaqueBacking: Boolean = true

    open fun opaque(): Boolean = _opaqueBacking

    open fun setOpaque(opaque: Boolean) {
        _opaqueBacking = opaque
    }

    private var _allowDuplicateIntersectionFunctionInvocationBacking: Boolean = true

    open fun allowDuplicateIntersectionFunctionInvocation(): Boolean = _allowDuplicateIntersectionFunctionInvocationBacking

    open fun setAllowDuplicateIntersectionFunctionInvocation(allow_duplicate_intersection_function_invocation: Boolean) {
        _allowDuplicateIntersectionFunctionInvocationBacking = allow_duplicate_intersection_function_invocation
    }

    private var _labelBacking: NSString? = null

    open fun label(): NSString? = _labelBacking

    open fun setLabel(label: NSString?) {
        _labelBacking = label
    }

    private var _primitiveDataBufferBacking: MTLBuffer? = null

    open fun primitiveDataBuffer(): MTLBuffer? = _primitiveDataBufferBacking

    open fun setPrimitiveDataBuffer(primitive_data_buffer: MTLBuffer?) {
        _primitiveDataBufferBacking = primitive_data_buffer
    }

    private var _primitiveDataBufferOffsetBacking: NSUInteger = 0uL

    open fun primitiveDataBufferOffset(): NSUInteger = _primitiveDataBufferOffsetBacking

    open fun setPrimitiveDataBufferOffset(primitive_data_buffer_offset: NSUInteger) {
        _primitiveDataBufferOffsetBacking = primitive_data_buffer_offset
    }

    private var _primitiveDataStrideBacking: NSUInteger = 0uL

    open fun primitiveDataStride(): NSUInteger = _primitiveDataStrideBacking

    open fun setPrimitiveDataStride(primitive_data_stride: NSUInteger) {
        _primitiveDataStrideBacking = primitive_data_stride
    }

    private var _primitiveDataElementSizeBacking: NSUInteger = 0uL

    open fun primitiveDataElementSize(): NSUInteger = _primitiveDataElementSizeBacking

    open fun setPrimitiveDataElementSize(primitive_data_element_size: NSUInteger) {
        _primitiveDataElementSizeBacking = primitive_data_element_size
    }

    override fun copy(): Any = this

    companion object {
        fun init(): MTLAccelerationStructureGeometryDescriptor = MTLAccelerationStructureGeometryDescriptor()

        fun new(): MTLAccelerationStructureGeometryDescriptor = MTLAccelerationStructureGeometryDescriptor()
    }
}

/**
 * Descriptor for a primitive acceleration structure.
 */
open class MTLPrimitiveAccelerationStructureDescriptor :
    MTLAccelerationStructureDescriptor(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLPrimitiveAccelerationStructureDescriptor

    private var _geometryDescriptorsBacking: NSArray<MTLAccelerationStructureGeometryDescriptor>? = null

    open fun geometryDescriptors(): NSArray<MTLAccelerationStructureGeometryDescriptor>? = _geometryDescriptorsBacking

    open fun setGeometryDescriptors(geometry_descriptors: NSArray<MTLAccelerationStructureGeometryDescriptor>?) {
        _geometryDescriptorsBacking = geometry_descriptors
    }

    private var _motionStartBorderModeBacking: MTLMotionBorderMode = MTLMotionBorderMode.Clamp

    open fun motionStartBorderMode(): MTLMotionBorderMode = _motionStartBorderModeBacking

    open fun setMotionStartBorderMode(motion_start_border_mode: MTLMotionBorderMode) {
        _motionStartBorderModeBacking = motion_start_border_mode
    }

    private var _motionEndBorderModeBacking: MTLMotionBorderMode = MTLMotionBorderMode.Clamp

    open fun motionEndBorderMode(): MTLMotionBorderMode = _motionEndBorderModeBacking

    open fun setMotionEndBorderMode(motion_end_border_mode: MTLMotionBorderMode) {
        _motionEndBorderModeBacking = motion_end_border_mode
    }

    private var _motionStartTimeBacking: Float = 0.0f

    open fun motionStartTime(): Float = _motionStartTimeBacking

    open fun setMotionStartTime(motion_start_time: Float) {
        _motionStartTimeBacking = motion_start_time
    }

    private var _motionEndTimeBacking: Float = 1.0f

    open fun motionEndTime(): Float = _motionEndTimeBacking

    open fun setMotionEndTime(motion_end_time: Float) {
        _motionEndTimeBacking = motion_end_time
    }

    private var _motionKeyframeCountBacking: NSUInteger = 1uL

    open fun motionKeyframeCount(): NSUInteger = _motionKeyframeCountBacking

    open fun setMotionKeyframeCount(motion_keyframe_count: NSUInteger) {
        _motionKeyframeCountBacking = motion_keyframe_count
    }

    override fun copy(): Any = this

    companion object {
        fun descriptor(): MTLPrimitiveAccelerationStructureDescriptor =
            MTLPrimitiveAccelerationStructureDescriptor()

        fun init(): MTLPrimitiveAccelerationStructureDescriptor =
            MTLPrimitiveAccelerationStructureDescriptor()

        fun new(): MTLPrimitiveAccelerationStructureDescriptor =
            MTLPrimitiveAccelerationStructureDescriptor()
    }
}

/**
 * Descriptor for triangle geometry.
 */
open class MTLAccelerationStructureTriangleGeometryDescriptor :
    MTLAccelerationStructureGeometryDescriptor(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLAccelerationStructureTriangleGeometryDescriptor

    private var _vertexBufferBacking: MTLBuffer? = null

    open fun vertexBuffer(): MTLBuffer? = _vertexBufferBacking

    open fun setVertexBuffer(vertex_buffer: MTLBuffer?) {
        _vertexBufferBacking = vertex_buffer
    }

    private var _vertexBufferOffsetBacking: NSUInteger = 0uL

    open fun vertexBufferOffset(): NSUInteger = _vertexBufferOffsetBacking

    open fun setVertexBufferOffset(vertex_buffer_offset: NSUInteger) {
        _vertexBufferOffsetBacking = vertex_buffer_offset
    }

    private var _vertexFormatBacking: MTLAttributeFormat = MTLAttributeFormat.Float3

    open fun vertexFormat(): MTLAttributeFormat = _vertexFormatBacking

    open fun setVertexFormat(vertex_format: MTLAttributeFormat) {
        _vertexFormatBacking = vertex_format
    }

    private var _vertexStrideBacking: NSUInteger = 0uL

    open fun vertexStride(): NSUInteger = _vertexStrideBacking

    open fun setVertexStride(vertex_stride: NSUInteger) {
        _vertexStrideBacking = vertex_stride
    }

    private var _indexBufferBacking: MTLBuffer? = null

    open fun indexBuffer(): MTLBuffer? = _indexBufferBacking

    open fun setIndexBuffer(index_buffer: MTLBuffer?) {
        _indexBufferBacking = index_buffer
    }

    private var _indexBufferOffsetBacking: NSUInteger = 0uL

    open fun indexBufferOffset(): NSUInteger = _indexBufferOffsetBacking

    open fun setIndexBufferOffset(index_buffer_offset: NSUInteger) {
        _indexBufferOffsetBacking = index_buffer_offset
    }

    private var _indexTypeBacking: MTLIndexType = MTLIndexType.UInt32

    open fun indexType(): MTLIndexType = _indexTypeBacking

    open fun setIndexType(index_type: MTLIndexType) {
        _indexTypeBacking = index_type
    }

    private var _triangleCountBacking: NSUInteger = 0uL

    open fun triangleCount(): NSUInteger = _triangleCountBacking

    open fun setTriangleCount(triangle_count: NSUInteger) {
        _triangleCountBacking = triangle_count
    }

    private var _transformationMatrixBufferBacking: MTLBuffer? = null

    open fun transformationMatrixBuffer(): MTLBuffer? = _transformationMatrixBufferBacking

    open fun setTransformationMatrixBuffer(transformation_matrix_buffer: MTLBuffer?) {
        _transformationMatrixBufferBacking = transformation_matrix_buffer
    }

    private var _transformationMatrixBufferOffsetBacking: NSUInteger = 0uL

    open fun transformationMatrixBufferOffset(): NSUInteger = _transformationMatrixBufferOffsetBacking

    open fun setTransformationMatrixBufferOffset(transformation_matrix_buffer_offset: NSUInteger) {
        _transformationMatrixBufferOffsetBacking = transformation_matrix_buffer_offset
    }

    private var _transformationMatrixLayoutBacking: MTLMatrixLayout = MTLMatrixLayout.ColumnMajor

    open fun transformationMatrixLayout(): MTLMatrixLayout = _transformationMatrixLayoutBacking

    open fun setTransformationMatrixLayout(transformation_matrix_layout: MTLMatrixLayout) {
        _transformationMatrixLayoutBacking = transformation_matrix_layout
    }

    override fun copy(): Any = this

    companion object {
        fun descriptor(): MTLAccelerationStructureTriangleGeometryDescriptor =
            MTLAccelerationStructureTriangleGeometryDescriptor()

        fun init(): MTLAccelerationStructureTriangleGeometryDescriptor =
            MTLAccelerationStructureTriangleGeometryDescriptor()

        fun new(): MTLAccelerationStructureTriangleGeometryDescriptor =
            MTLAccelerationStructureTriangleGeometryDescriptor()
    }
}

/**
 * Descriptor for bounding box geometry.
 */
open class MTLAccelerationStructureBoundingBoxGeometryDescriptor :
    MTLAccelerationStructureGeometryDescriptor(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLAccelerationStructureBoundingBoxGeometryDescriptor

    private var _boundingBoxBufferBacking: MTLBuffer? = null

    open fun boundingBoxBuffer(): MTLBuffer? = _boundingBoxBufferBacking

    open fun setBoundingBoxBuffer(bounding_box_buffer: MTLBuffer?) {
        _boundingBoxBufferBacking = bounding_box_buffer
    }

    private var _boundingBoxBufferOffsetBacking: NSUInteger = 0uL

    open fun boundingBoxBufferOffset(): NSUInteger = _boundingBoxBufferOffsetBacking

    open fun setBoundingBoxBufferOffset(bounding_box_buffer_offset: NSUInteger) {
        _boundingBoxBufferOffsetBacking = bounding_box_buffer_offset
    }

    private var _boundingBoxStrideBacking: NSUInteger = 24uL

    open fun boundingBoxStride(): NSUInteger = _boundingBoxStrideBacking

    open fun setBoundingBoxStride(bounding_box_stride: NSUInteger) {
        _boundingBoxStrideBacking = bounding_box_stride
    }

    private var _boundingBoxCountBacking: NSUInteger = 0uL

    open fun boundingBoxCount(): NSUInteger = _boundingBoxCountBacking

    open fun setBoundingBoxCount(bounding_box_count: NSUInteger) {
        _boundingBoxCountBacking = bounding_box_count
    }

    override fun copy(): Any = this

    companion object {
        fun descriptor(): MTLAccelerationStructureBoundingBoxGeometryDescriptor =
            MTLAccelerationStructureBoundingBoxGeometryDescriptor()

        fun init(): MTLAccelerationStructureBoundingBoxGeometryDescriptor =
            MTLAccelerationStructureBoundingBoxGeometryDescriptor()

        fun new(): MTLAccelerationStructureBoundingBoxGeometryDescriptor =
            MTLAccelerationStructureBoundingBoxGeometryDescriptor()
    }
}

/**
 * Motion keyframe data.
 */
open class MTLMotionKeyframeData :
    NSObject(),
    NSObjectProtocol {
    private var _bufferBacking: MTLBuffer? = null

    open fun buffer(): MTLBuffer? = _bufferBacking

    open fun setBuffer(buffer: MTLBuffer?) {
        _bufferBacking = buffer
    }

    private var _offsetBacking: NSUInteger = 0uL

    open fun offset(): NSUInteger = _offsetBacking

    open fun setOffset(offset: NSUInteger) {
        _offsetBacking = offset
    }

    companion object {
        fun data(): MTLMotionKeyframeData = MTLMotionKeyframeData()

        fun init(): MTLMotionKeyframeData = MTLMotionKeyframeData()

        fun new(): MTLMotionKeyframeData = MTLMotionKeyframeData()
    }
}

/**
 * Descriptor for motion triangle geometry.
 */
open class MTLAccelerationStructureMotionTriangleGeometryDescriptor :
    MTLAccelerationStructureGeometryDescriptor(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLAccelerationStructureMotionTriangleGeometryDescriptor

    private var _vertexBuffersBacking: NSArray<MTLMotionKeyframeData> = NSArray()

    open fun vertexBuffers(): NSArray<MTLMotionKeyframeData> = _vertexBuffersBacking

    open fun setVertexBuffers(vertex_buffers: NSArray<MTLMotionKeyframeData>) {
        _vertexBuffersBacking = vertex_buffers
    }

    private var _vertexFormatBacking: MTLAttributeFormat = MTLAttributeFormat.Float3

    open fun vertexFormat(): MTLAttributeFormat = _vertexFormatBacking

    open fun setVertexFormat(vertex_format: MTLAttributeFormat) {
        _vertexFormatBacking = vertex_format
    }

    private var _vertexStrideBacking: NSUInteger = 0uL

    open fun vertexStride(): NSUInteger = _vertexStrideBacking

    open fun setVertexStride(vertex_stride: NSUInteger) {
        _vertexStrideBacking = vertex_stride
    }

    private var _indexBufferBacking: MTLBuffer? = null

    open fun indexBuffer(): MTLBuffer? = _indexBufferBacking

    open fun setIndexBuffer(index_buffer: MTLBuffer?) {
        _indexBufferBacking = index_buffer
    }

    private var _indexBufferOffsetBacking: NSUInteger = 0uL

    open fun indexBufferOffset(): NSUInteger = _indexBufferOffsetBacking

    open fun setIndexBufferOffset(index_buffer_offset: NSUInteger) {
        _indexBufferOffsetBacking = index_buffer_offset
    }

    private var _indexTypeBacking: MTLIndexType = MTLIndexType.UInt32

    open fun indexType(): MTLIndexType = _indexTypeBacking

    open fun setIndexType(index_type: MTLIndexType) {
        _indexTypeBacking = index_type
    }

    private var _triangleCountBacking: NSUInteger = 0uL

    open fun triangleCount(): NSUInteger = _triangleCountBacking

    open fun setTriangleCount(triangle_count: NSUInteger) {
        _triangleCountBacking = triangle_count
    }

    private var _transformationMatrixBufferBacking: MTLBuffer? = null

    open fun transformationMatrixBuffer(): MTLBuffer? = _transformationMatrixBufferBacking

    open fun setTransformationMatrixBuffer(transformation_matrix_buffer: MTLBuffer?) {
        _transformationMatrixBufferBacking = transformation_matrix_buffer
    }

    private var _transformationMatrixBufferOffsetBacking: NSUInteger = 0uL

    open fun transformationMatrixBufferOffset(): NSUInteger = _transformationMatrixBufferOffsetBacking

    open fun setTransformationMatrixBufferOffset(transformation_matrix_buffer_offset: NSUInteger) {
        _transformationMatrixBufferOffsetBacking = transformation_matrix_buffer_offset
    }

    private var _transformationMatrixLayoutBacking: MTLMatrixLayout = MTLMatrixLayout.ColumnMajor

    open fun transformationMatrixLayout(): MTLMatrixLayout = _transformationMatrixLayoutBacking

    open fun setTransformationMatrixLayout(transformation_matrix_layout: MTLMatrixLayout) {
        _transformationMatrixLayoutBacking = transformation_matrix_layout
    }

    override fun copy(): Any = this

    companion object {
        fun descriptor(): MTLAccelerationStructureMotionTriangleGeometryDescriptor =
            MTLAccelerationStructureMotionTriangleGeometryDescriptor()

        fun init(): MTLAccelerationStructureMotionTriangleGeometryDescriptor =
            MTLAccelerationStructureMotionTriangleGeometryDescriptor()

        fun new(): MTLAccelerationStructureMotionTriangleGeometryDescriptor =
            MTLAccelerationStructureMotionTriangleGeometryDescriptor()
    }
}

/**
 * Descriptor for motion bounding box geometry.
 */
open class MTLAccelerationStructureMotionBoundingBoxGeometryDescriptor :
    MTLAccelerationStructureGeometryDescriptor(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLAccelerationStructureMotionBoundingBoxGeometryDescriptor

    private var _boundingBoxBuffersBacking: NSArray<MTLMotionKeyframeData> = NSArray()

    open fun boundingBoxBuffers(): NSArray<MTLMotionKeyframeData> = _boundingBoxBuffersBacking

    open fun setBoundingBoxBuffers(bounding_box_buffers: NSArray<MTLMotionKeyframeData>) {
        _boundingBoxBuffersBacking = bounding_box_buffers
    }

    private var _boundingBoxStrideBacking: NSUInteger = 24uL

    open fun boundingBoxStride(): NSUInteger = _boundingBoxStrideBacking

    open fun setBoundingBoxStride(bounding_box_stride: NSUInteger) {
        _boundingBoxStrideBacking = bounding_box_stride
    }

    private var _boundingBoxCountBacking: NSUInteger = 0uL

    open fun boundingBoxCount(): NSUInteger = _boundingBoxCountBacking

    open fun setBoundingBoxCount(bounding_box_count: NSUInteger) {
        _boundingBoxCountBacking = bounding_box_count
    }

    override fun copy(): Any = this

    companion object {
        fun descriptor(): MTLAccelerationStructureMotionBoundingBoxGeometryDescriptor =
            MTLAccelerationStructureMotionBoundingBoxGeometryDescriptor()

        fun init(): MTLAccelerationStructureMotionBoundingBoxGeometryDescriptor =
            MTLAccelerationStructureMotionBoundingBoxGeometryDescriptor()

        fun new(): MTLAccelerationStructureMotionBoundingBoxGeometryDescriptor =
            MTLAccelerationStructureMotionBoundingBoxGeometryDescriptor()
    }
}

/**
 * Descriptor for curve geometry.
 */
open class MTLAccelerationStructureCurveGeometryDescriptor :
    MTLAccelerationStructureGeometryDescriptor(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLAccelerationStructureCurveGeometryDescriptor

    private var _controlPointBufferBacking: MTLBuffer? = null

    open fun controlPointBuffer(): MTLBuffer? = _controlPointBufferBacking

    open fun setControlPointBuffer(control_point_buffer: MTLBuffer?) {
        _controlPointBufferBacking = control_point_buffer
    }

    private var _controlPointBufferOffsetBacking: NSUInteger = 0uL

    open fun controlPointBufferOffset(): NSUInteger = _controlPointBufferOffsetBacking

    open fun setControlPointBufferOffset(control_point_buffer_offset: NSUInteger) {
        _controlPointBufferOffsetBacking = control_point_buffer_offset
    }

    private var _controlPointCountBacking: NSUInteger = 0uL

    open fun controlPointCount(): NSUInteger = _controlPointCountBacking

    open fun setControlPointCount(control_point_count: NSUInteger) {
        _controlPointCountBacking = control_point_count
    }

    private var _controlPointStrideBacking: NSUInteger = 0uL

    open fun controlPointStride(): NSUInteger = _controlPointStrideBacking

    open fun setControlPointStride(control_point_stride: NSUInteger) {
        _controlPointStrideBacking = control_point_stride
    }

    private var _controlPointFormatBacking: MTLAttributeFormat = MTLAttributeFormat.Float3

    open fun controlPointFormat(): MTLAttributeFormat = _controlPointFormatBacking

    open fun setControlPointFormat(control_point_format: MTLAttributeFormat) {
        _controlPointFormatBacking = control_point_format
    }

    private var _radiusBufferBacking: MTLBuffer? = null

    open fun radiusBuffer(): MTLBuffer? = _radiusBufferBacking

    open fun setRadiusBuffer(radius_buffer: MTLBuffer?) {
        _radiusBufferBacking = radius_buffer
    }

    private var _radiusBufferOffsetBacking: NSUInteger = 0uL

    open fun radiusBufferOffset(): NSUInteger = _radiusBufferOffsetBacking

    open fun setRadiusBufferOffset(radius_buffer_offset: NSUInteger) {
        _radiusBufferOffsetBacking = radius_buffer_offset
    }

    private var _radiusFormatBacking: MTLAttributeFormat = MTLAttributeFormat.Float

    open fun radiusFormat(): MTLAttributeFormat = _radiusFormatBacking

    open fun setRadiusFormat(radius_format: MTLAttributeFormat) {
        _radiusFormatBacking = radius_format
    }

    private var _radiusStrideBacking: NSUInteger = 0uL

    open fun radiusStride(): NSUInteger = _radiusStrideBacking

    open fun setRadiusStride(radius_stride: NSUInteger) {
        _radiusStrideBacking = radius_stride
    }

    private var _indexBufferBacking: MTLBuffer? = null

    open fun indexBuffer(): MTLBuffer? = _indexBufferBacking

    open fun setIndexBuffer(index_buffer: MTLBuffer?) {
        _indexBufferBacking = index_buffer
    }

    private var _indexBufferOffsetBacking: NSUInteger = 0uL

    open fun indexBufferOffset(): NSUInteger = _indexBufferOffsetBacking

    open fun setIndexBufferOffset(index_buffer_offset: NSUInteger) {
        _indexBufferOffsetBacking = index_buffer_offset
    }

    private var _indexTypeBacking: MTLIndexType = MTLIndexType.UInt32

    open fun indexType(): MTLIndexType = _indexTypeBacking

    open fun setIndexType(index_type: MTLIndexType) {
        _indexTypeBacking = index_type
    }

    private var _segmentCountBacking: NSUInteger = 0uL

    open fun segmentCount(): NSUInteger = _segmentCountBacking

    open fun setSegmentCount(segment_count: NSUInteger) {
        _segmentCountBacking = segment_count
    }

    private var _segmentControlPointCountBacking: NSUInteger = 2uL

    open fun segmentControlPointCount(): NSUInteger = _segmentControlPointCountBacking

    open fun setSegmentControlPointCount(segment_control_point_count: NSUInteger) {
        _segmentControlPointCountBacking = segment_control_point_count
    }

    private var _curveTypeBacking: MTLCurveType = MTLCurveType.Round

    open fun curveType(): MTLCurveType = _curveTypeBacking

    open fun setCurveType(curve_type: MTLCurveType) {
        _curveTypeBacking = curve_type
    }

    private var _curveBasisBacking: MTLCurveBasis = MTLCurveBasis.BSpline

    open fun curveBasis(): MTLCurveBasis = _curveBasisBacking

    open fun setCurveBasis(curve_basis: MTLCurveBasis) {
        _curveBasisBacking = curve_basis
    }

    private var _curveEndCapsBacking: MTLCurveEndCaps = MTLCurveEndCaps.None

    open fun curveEndCaps(): MTLCurveEndCaps = _curveEndCapsBacking

    open fun setCurveEndCaps(curve_end_caps: MTLCurveEndCaps) {
        _curveEndCapsBacking = curve_end_caps
    }

    override fun copy(): Any = this

    companion object {
        fun descriptor(): MTLAccelerationStructureCurveGeometryDescriptor =
            MTLAccelerationStructureCurveGeometryDescriptor()

        fun init(): MTLAccelerationStructureCurveGeometryDescriptor =
            MTLAccelerationStructureCurveGeometryDescriptor()

        fun new(): MTLAccelerationStructureCurveGeometryDescriptor =
            MTLAccelerationStructureCurveGeometryDescriptor()
    }
}

/**
 * Descriptor for motion curve geometry.
 */
open class MTLAccelerationStructureMotionCurveGeometryDescriptor :
    MTLAccelerationStructureGeometryDescriptor(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLAccelerationStructureMotionCurveGeometryDescriptor

    private var _controlPointBuffersBacking: NSArray<MTLMotionKeyframeData> = NSArray()

    open fun controlPointBuffers(): NSArray<MTLMotionKeyframeData> = _controlPointBuffersBacking

    open fun setControlPointBuffers(control_point_buffers: NSArray<MTLMotionKeyframeData>) {
        _controlPointBuffersBacking = control_point_buffers
    }

    private var _controlPointCountBacking: NSUInteger = 0uL

    open fun controlPointCount(): NSUInteger = _controlPointCountBacking

    open fun setControlPointCount(control_point_count: NSUInteger) {
        _controlPointCountBacking = control_point_count
    }

    private var _controlPointStrideBacking: NSUInteger = 0uL

    open fun controlPointStride(): NSUInteger = _controlPointStrideBacking

    open fun setControlPointStride(control_point_stride: NSUInteger) {
        _controlPointStrideBacking = control_point_stride
    }

    private var _controlPointFormatBacking: MTLAttributeFormat = MTLAttributeFormat.Float3

    open fun controlPointFormat(): MTLAttributeFormat = _controlPointFormatBacking

    open fun setControlPointFormat(control_point_format: MTLAttributeFormat) {
        _controlPointFormatBacking = control_point_format
    }

    private var _radiusBuffersBacking: NSArray<MTLMotionKeyframeData> = NSArray()

    open fun radiusBuffers(): NSArray<MTLMotionKeyframeData> = _radiusBuffersBacking

    open fun setRadiusBuffers(radius_buffers: NSArray<MTLMotionKeyframeData>) {
        _radiusBuffersBacking = radius_buffers
    }

    private var _radiusFormatBacking: MTLAttributeFormat = MTLAttributeFormat.Float

    open fun radiusFormat(): MTLAttributeFormat = _radiusFormatBacking

    open fun setRadiusFormat(radius_format: MTLAttributeFormat) {
        _radiusFormatBacking = radius_format
    }

    private var _radiusStrideBacking: NSUInteger = 4uL

    open fun radiusStride(): NSUInteger = _radiusStrideBacking

    open fun setRadiusStride(radius_stride: NSUInteger) {
        _radiusStrideBacking = radius_stride
    }

    private var _indexBufferBacking: MTLBuffer? = null

    open fun indexBuffer(): MTLBuffer? = _indexBufferBacking

    open fun setIndexBuffer(index_buffer: MTLBuffer?) {
        _indexBufferBacking = index_buffer
    }

    private var _indexBufferOffsetBacking: NSUInteger = 0uL

    open fun indexBufferOffset(): NSUInteger = _indexBufferOffsetBacking

    open fun setIndexBufferOffset(index_buffer_offset: NSUInteger) {
        _indexBufferOffsetBacking = index_buffer_offset
    }

    private var _indexTypeBacking: MTLIndexType = MTLIndexType.UInt32

    open fun indexType(): MTLIndexType = _indexTypeBacking

    open fun setIndexType(index_type: MTLIndexType) {
        _indexTypeBacking = index_type
    }

    private var _segmentCountBacking: NSUInteger = 0uL

    open fun segmentCount(): NSUInteger = _segmentCountBacking

    open fun setSegmentCount(segment_count: NSUInteger) {
        _segmentCountBacking = segment_count
    }

    private var _segmentControlPointCountBacking: NSUInteger = 2uL

    open fun segmentControlPointCount(): NSUInteger = _segmentControlPointCountBacking

    open fun setSegmentControlPointCount(segment_control_point_count: NSUInteger) {
        _segmentControlPointCountBacking = segment_control_point_count
    }

    private var _curveTypeBacking: MTLCurveType = MTLCurveType.Round

    open fun curveType(): MTLCurveType = _curveTypeBacking

    open fun setCurveType(curve_type: MTLCurveType) {
        _curveTypeBacking = curve_type
    }

    private var _curveBasisBacking: MTLCurveBasis = MTLCurveBasis.BSpline

    open fun curveBasis(): MTLCurveBasis = _curveBasisBacking

    open fun setCurveBasis(curve_basis: MTLCurveBasis) {
        _curveBasisBacking = curve_basis
    }

    private var _curveEndCapsBacking: MTLCurveEndCaps = MTLCurveEndCaps.None

    open fun curveEndCaps(): MTLCurveEndCaps = _curveEndCapsBacking

    open fun setCurveEndCaps(curve_end_caps: MTLCurveEndCaps) {
        _curveEndCapsBacking = curve_end_caps
    }

    override fun copy(): Any = this

    companion object {
        fun descriptor(): MTLAccelerationStructureMotionCurveGeometryDescriptor =
            MTLAccelerationStructureMotionCurveGeometryDescriptor()

        fun init(): MTLAccelerationStructureMotionCurveGeometryDescriptor =
            MTLAccelerationStructureMotionCurveGeometryDescriptor()

        fun new(): MTLAccelerationStructureMotionCurveGeometryDescriptor =
            MTLAccelerationStructureMotionCurveGeometryDescriptor()
    }
}

/**
 * Descriptor for an instance acceleration structure.
 */
open class MTLInstanceAccelerationStructureDescriptor :
    MTLAccelerationStructureDescriptor(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLInstanceAccelerationStructureDescriptor

    private var _instanceDescriptorBufferBacking: MTLBuffer? = null

    open fun instanceDescriptorBuffer(): MTLBuffer? = _instanceDescriptorBufferBacking

    open fun setInstanceDescriptorBuffer(instance_descriptor_buffer: MTLBuffer?) {
        _instanceDescriptorBufferBacking = instance_descriptor_buffer
    }

    private var _instanceDescriptorBufferOffsetBacking: NSUInteger = 0uL

    open fun instanceDescriptorBufferOffset(): NSUInteger = _instanceDescriptorBufferOffsetBacking

    open fun setInstanceDescriptorBufferOffset(instance_descriptor_buffer_offset: NSUInteger) {
        _instanceDescriptorBufferOffsetBacking = instance_descriptor_buffer_offset
    }

    private var _instanceDescriptorStrideBacking: NSUInteger = 0uL

    open fun instanceDescriptorStride(): NSUInteger = _instanceDescriptorStrideBacking

    open fun setInstanceDescriptorStride(instance_descriptor_stride: NSUInteger) {
        _instanceDescriptorStrideBacking = instance_descriptor_stride
    }

    private var _instanceCountBacking: NSUInteger = 0uL

    open fun instanceCount(): NSUInteger = _instanceCountBacking

    open fun setInstanceCount(instance_count: NSUInteger) {
        _instanceCountBacking = instance_count
    }

    private var _instancedAccelerationStructuresBacking: NSArray<MTLAccelerationStructure>? = null

    open fun instancedAccelerationStructures(): NSArray<MTLAccelerationStructure>? = _instancedAccelerationStructuresBacking

    open fun setInstancedAccelerationStructures(instanced_acceleration_structures: NSArray<MTLAccelerationStructure>?) {
        _instancedAccelerationStructuresBacking = instanced_acceleration_structures
    }

    private var _instanceDescriptorTypeBacking: MTLAccelerationStructureInstanceDescriptorType = MTLAccelerationStructureInstanceDescriptorType.Default

    open fun instanceDescriptorType(): MTLAccelerationStructureInstanceDescriptorType = _instanceDescriptorTypeBacking

    open fun setInstanceDescriptorType(instance_descriptor_type: MTLAccelerationStructureInstanceDescriptorType) {
        _instanceDescriptorTypeBacking = instance_descriptor_type
    }

    private var _motionTransformBufferBacking: MTLBuffer? = null

    open fun motionTransformBuffer(): MTLBuffer? = _motionTransformBufferBacking

    open fun setMotionTransformBuffer(motion_transform_buffer: MTLBuffer?) {
        _motionTransformBufferBacking = motion_transform_buffer
    }

    private var _motionTransformBufferOffsetBacking: NSUInteger = 0uL

    open fun motionTransformBufferOffset(): NSUInteger = _motionTransformBufferOffsetBacking

    open fun setMotionTransformBufferOffset(motion_transform_buffer_offset: NSUInteger) {
        _motionTransformBufferOffsetBacking = motion_transform_buffer_offset
    }

    private var _motionTransformCountBacking: NSUInteger = 0uL

    open fun motionTransformCount(): NSUInteger = _motionTransformCountBacking

    open fun setMotionTransformCount(motion_transform_count: NSUInteger) {
        _motionTransformCountBacking = motion_transform_count
    }

    private var _instanceTransformationMatrixLayoutBacking: MTLMatrixLayout = MTLMatrixLayout.ColumnMajor

    open fun instanceTransformationMatrixLayout(): MTLMatrixLayout = _instanceTransformationMatrixLayoutBacking

    open fun setInstanceTransformationMatrixLayout(instance_transformation_matrix_layout: MTLMatrixLayout) {
        _instanceTransformationMatrixLayoutBacking = instance_transformation_matrix_layout
    }

    private var _motionTransformTypeBacking: MTLTransformType = MTLTransformType.PackedFloat4x3

    open fun motionTransformType(): MTLTransformType = _motionTransformTypeBacking

    open fun setMotionTransformType(motion_transform_type: MTLTransformType) {
        _motionTransformTypeBacking = motion_transform_type
    }

    private var _motionTransformStrideBacking: NSUInteger = 0uL

    open fun motionTransformStride(): NSUInteger = _motionTransformStrideBacking

    open fun setMotionTransformStride(motion_transform_stride: NSUInteger) {
        _motionTransformStrideBacking = motion_transform_stride
    }

    override fun copy(): Any = this

    companion object {
        fun descriptor(): MTLInstanceAccelerationStructureDescriptor =
            MTLInstanceAccelerationStructureDescriptor()

        fun init(): MTLInstanceAccelerationStructureDescriptor =
            MTLInstanceAccelerationStructureDescriptor()

        fun new(): MTLInstanceAccelerationStructureDescriptor =
            MTLInstanceAccelerationStructureDescriptor()
    }
}

/**
 * Descriptor for an indirect instance acceleration structure.
 */
open class MTLIndirectInstanceAccelerationStructureDescriptor :
    MTLAccelerationStructureDescriptor(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLIndirectInstanceAccelerationStructureDescriptor

    private var _instanceDescriptorBufferBacking: MTLBuffer? = null

    open fun instanceDescriptorBuffer(): MTLBuffer? = _instanceDescriptorBufferBacking

    open fun setInstanceDescriptorBuffer(instance_descriptor_buffer: MTLBuffer?) {
        _instanceDescriptorBufferBacking = instance_descriptor_buffer
    }

    private var _instanceDescriptorBufferOffsetBacking: NSUInteger = 0uL

    open fun instanceDescriptorBufferOffset(): NSUInteger = _instanceDescriptorBufferOffsetBacking

    open fun setInstanceDescriptorBufferOffset(instance_descriptor_buffer_offset: NSUInteger) {
        _instanceDescriptorBufferOffsetBacking = instance_descriptor_buffer_offset
    }

    private var _instanceDescriptorStrideBacking: NSUInteger = 0uL

    open fun instanceDescriptorStride(): NSUInteger = _instanceDescriptorStrideBacking

    open fun setInstanceDescriptorStride(instance_descriptor_stride: NSUInteger) {
        _instanceDescriptorStrideBacking = instance_descriptor_stride
    }

    private var _maxInstanceCountBacking: NSUInteger = 0uL

    open fun maxInstanceCount(): NSUInteger = _maxInstanceCountBacking

    open fun setMaxInstanceCount(max_instance_count: NSUInteger) {
        _maxInstanceCountBacking = max_instance_count
    }

    private var _instanceCountBufferBacking: MTLBuffer? = null

    open fun instanceCountBuffer(): MTLBuffer? = _instanceCountBufferBacking

    open fun setInstanceCountBuffer(instance_count_buffer: MTLBuffer?) {
        _instanceCountBufferBacking = instance_count_buffer
    }

    private var _instanceCountBufferOffsetBacking: NSUInteger = 0uL

    open fun instanceCountBufferOffset(): NSUInteger = _instanceCountBufferOffsetBacking

    open fun setInstanceCountBufferOffset(instance_count_buffer_offset: NSUInteger) {
        _instanceCountBufferOffsetBacking = instance_count_buffer_offset
    }

    private var _instanceDescriptorTypeBacking: MTLAccelerationStructureInstanceDescriptorType = MTLAccelerationStructureInstanceDescriptorType.Indirect

    open fun instanceDescriptorType(): MTLAccelerationStructureInstanceDescriptorType = _instanceDescriptorTypeBacking

    open fun setInstanceDescriptorType(instance_descriptor_type: MTLAccelerationStructureInstanceDescriptorType) {
        _instanceDescriptorTypeBacking = instance_descriptor_type
    }

    private var _motionTransformBufferBacking: MTLBuffer? = null

    open fun motionTransformBuffer(): MTLBuffer? = _motionTransformBufferBacking

    open fun setMotionTransformBuffer(motion_transform_buffer: MTLBuffer?) {
        _motionTransformBufferBacking = motion_transform_buffer
    }

    private var _motionTransformBufferOffsetBacking: NSUInteger = 0uL

    open fun motionTransformBufferOffset(): NSUInteger = _motionTransformBufferOffsetBacking

    open fun setMotionTransformBufferOffset(motion_transform_buffer_offset: NSUInteger) {
        _motionTransformBufferOffsetBacking = motion_transform_buffer_offset
    }

    private var _maxMotionTransformCountBacking: NSUInteger = 0uL

    open fun maxMotionTransformCount(): NSUInteger = _maxMotionTransformCountBacking

    open fun setMaxMotionTransformCount(max_motion_transform_count: NSUInteger) {
        _maxMotionTransformCountBacking = max_motion_transform_count
    }

    private var _motionTransformCountBufferBacking: MTLBuffer? = null

    open fun motionTransformCountBuffer(): MTLBuffer? = _motionTransformCountBufferBacking

    open fun setMotionTransformCountBuffer(motion_transform_count_buffer: MTLBuffer?) {
        _motionTransformCountBufferBacking = motion_transform_count_buffer
    }

    private var _motionTransformCountBufferOffsetBacking: NSUInteger = 0uL

    open fun motionTransformCountBufferOffset(): NSUInteger = _motionTransformCountBufferOffsetBacking

    open fun setMotionTransformCountBufferOffset(motion_transform_count_buffer_offset: NSUInteger) {
        _motionTransformCountBufferOffsetBacking = motion_transform_count_buffer_offset
    }

    private var _instanceTransformationMatrixLayoutBacking: MTLMatrixLayout = MTLMatrixLayout.ColumnMajor

    open fun instanceTransformationMatrixLayout(): MTLMatrixLayout = _instanceTransformationMatrixLayoutBacking

    open fun setInstanceTransformationMatrixLayout(instance_transformation_matrix_layout: MTLMatrixLayout) {
        _instanceTransformationMatrixLayoutBacking = instance_transformation_matrix_layout
    }

    private var _motionTransformTypeBacking: MTLTransformType = MTLTransformType.PackedFloat4x3

    open fun motionTransformType(): MTLTransformType = _motionTransformTypeBacking

    open fun setMotionTransformType(motion_transform_type: MTLTransformType) {
        _motionTransformTypeBacking = motion_transform_type
    }

    private var _motionTransformStrideBacking: NSUInteger = 0uL

    open fun motionTransformStride(): NSUInteger = _motionTransformStrideBacking

    open fun setMotionTransformStride(motion_transform_stride: NSUInteger) {
        _motionTransformStrideBacking = motion_transform_stride
    }

    override fun copy(): Any = this

    companion object {
        fun descriptor(): MTLIndirectInstanceAccelerationStructureDescriptor =
            MTLIndirectInstanceAccelerationStructureDescriptor()

        fun init(): MTLIndirectInstanceAccelerationStructureDescriptor =
            MTLIndirectInstanceAccelerationStructureDescriptor()

        fun new(): MTLIndirectInstanceAccelerationStructureDescriptor =
            MTLIndirectInstanceAccelerationStructureDescriptor()
    }
}

/**
 * Protocol for acceleration structure resources.
 */
interface MTLAccelerationStructure : MTLResource {
    fun size(): NSUInteger = 0uL

    fun gpuResourceID(): MTLResourceID = MTLResourceID()
}
