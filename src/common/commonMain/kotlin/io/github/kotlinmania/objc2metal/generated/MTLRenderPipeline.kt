// port-lint: source generated/MTLRenderPipeline.rs
package io.github.kotlinmania.objc2metal.generated

import io.github.kotlinmania.objc2foundation.NSArray
import io.github.kotlinmania.objc2foundation.NSCopying
import io.github.kotlinmania.objc2foundation.NSObject
import io.github.kotlinmania.objc2foundation.NSObjectProtocol
import io.github.kotlinmania.objc2foundation.NSString
import io.github.kotlinmania.objc2foundation.NSUInteger

/**
 * Blend factor applied to source and destination blend operations.
 */
data class MTLBlendFactor(
    val rawValue: NSUInteger = 0uL,
) {
    companion object {
        val Zero = MTLBlendFactor(0uL)
        val One = MTLBlendFactor(1uL)
        val SourceColor = MTLBlendFactor(2uL)
        val OneMinusSourceColor = MTLBlendFactor(3uL)
        val SourceAlpha = MTLBlendFactor(4uL)
        val OneMinusSourceAlpha = MTLBlendFactor(5uL)
        val DestinationColor = MTLBlendFactor(6uL)
        val OneMinusDestinationColor = MTLBlendFactor(7uL)
        val DestinationAlpha = MTLBlendFactor(8uL)
        val OneMinusDestinationAlpha = MTLBlendFactor(9uL)
        val SourceAlphaSaturated = MTLBlendFactor(10uL)
        val BlendColor = MTLBlendFactor(11uL)
        val OneMinusBlendColor = MTLBlendFactor(12uL)
        val BlendAlpha = MTLBlendFactor(13uL)
        val OneMinusBlendAlpha = MTLBlendFactor(14uL)
        val Source1Color = MTLBlendFactor(15uL)
        val OneMinusSource1Color = MTLBlendFactor(16uL)
        val Source1Alpha = MTLBlendFactor(17uL)
        val OneMinusSource1Alpha = MTLBlendFactor(18uL)
        const val ENCODING: String = "Q"
        const val ENCODING_REF: String = "^Q"
    }
}

/**
 * Blend operation applied to blend factors.
 */
data class MTLBlendOperation(
    val rawValue: NSUInteger = 0uL,
) {
    companion object {
        val Add = MTLBlendOperation(0uL)
        val Subtract = MTLBlendOperation(1uL)
        val ReverseSubtract = MTLBlendOperation(2uL)
        val Min = MTLBlendOperation(3uL)
        val Max = MTLBlendOperation(4uL)
        const val ENCODING: String = "Q"
        const val ENCODING_REF: String = "^Q"
    }
}

/**
 * Color write mask options.
 */
data class MTLColorWriteMask(
    val rawValue: NSUInteger = 0uL,
) {
    companion object {
        val None = MTLColorWriteMask(0uL)
        val Red = MTLColorWriteMask(1uL shl 3)
        val Green = MTLColorWriteMask(1uL shl 2)
        val Blue = MTLColorWriteMask(1uL shl 1)
        val Alpha = MTLColorWriteMask(1uL shl 0)
        val All = MTLColorWriteMask(0xfuL)
        const val ENCODING: String = "Q"
        const val ENCODING_REF: String = "^Q"
    }
}

/**
 * Primitive topology classes.
 */
data class MTLPrimitiveTopologyClass(
    val rawValue: NSUInteger = 0uL,
) {
    companion object {
        val Unspecified = MTLPrimitiveTopologyClass(0uL)
        val Point = MTLPrimitiveTopologyClass(1uL)
        val Line = MTLPrimitiveTopologyClass(2uL)
        val Triangle = MTLPrimitiveTopologyClass(3uL)
        const val ENCODING: String = "Q"
        const val ENCODING_REF: String = "^Q"
    }
}

/**
 * Tessellation partition modes.
 */
data class MTLTessellationPartitionMode(
    val rawValue: NSUInteger = 0uL,
) {
    companion object {
        val Pow2 = MTLTessellationPartitionMode(0uL)
        val Integer = MTLTessellationPartitionMode(1uL)
        val FractionalOdd = MTLTessellationPartitionMode(2uL)
        val FractionalEven = MTLTessellationPartitionMode(3uL)
        const val ENCODING: String = "Q"
        const val ENCODING_REF: String = "^Q"
    }
}

/**
 * Tessellation factor step functions.
 */
data class MTLTessellationFactorStepFunction(
    val rawValue: NSUInteger = 0uL,
) {
    companion object {
        val Constant = MTLTessellationFactorStepFunction(0uL)
        val PerPatch = MTLTessellationFactorStepFunction(1uL)
        val PerInstance = MTLTessellationFactorStepFunction(2uL)
        val PerPatchAndPerInstance = MTLTessellationFactorStepFunction(3uL)
        const val ENCODING: String = "Q"
        const val ENCODING_REF: String = "^Q"
    }
}

/**
 * Tessellation factor formats.
 */
data class MTLTessellationFactorFormat(
    val rawValue: NSUInteger = 0uL,
) {
    companion object {
        val Half = MTLTessellationFactorFormat(0uL)
        const val ENCODING: String = "Q"
        const val ENCODING_REF: String = "^Q"
    }
}

/**
 * Tessellation control point index types.
 */
data class MTLTessellationControlPointIndexType(
    val rawValue: NSUInteger = 0uL,
) {
    companion object {
        val None = MTLTessellationControlPointIndexType(0uL)
        val UInt16 = MTLTessellationControlPointIndexType(1uL)
        val UInt32 = MTLTessellationControlPointIndexType(2uL)
        const val ENCODING: String = "Q"
        const val ENCODING_REF: String = "^Q"
    }
}

/**
 * Color attachment descriptor for a render pipeline.
 */
open class MTLRenderPipelineColorAttachmentDescriptor :
    NSObject(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLRenderPipelineColorAttachmentDescriptor

    private var _pixelFormatBacking: MTLPixelFormat = MTLPixelFormat.Invalid

    open fun pixelFormat(): MTLPixelFormat = _pixelFormatBacking

    open fun setPixelFormat(pixel_format: MTLPixelFormat) {
        _pixelFormatBacking = pixel_format
    }

    private var _isBlendingEnabledBacking: Boolean = false

    open fun isBlendingEnabled(): Boolean = _isBlendingEnabledBacking

    open fun setBlendingEnabled(blending_enabled: Boolean) {
        _isBlendingEnabledBacking = blending_enabled
    }

    private var _sourceRGBBlendFactorBacking: MTLBlendFactor = MTLBlendFactor.One

    open fun sourceRGBBlendFactor(): MTLBlendFactor = _sourceRGBBlendFactorBacking

    open fun setSourceRGBBlendFactor(source_rgb_blend_factor: MTLBlendFactor) {
        _sourceRGBBlendFactorBacking = source_rgb_blend_factor
    }

    private var _destinationRGBBlendFactorBacking: MTLBlendFactor = MTLBlendFactor.Zero

    open fun destinationRGBBlendFactor(): MTLBlendFactor = _destinationRGBBlendFactorBacking

    open fun setDestinationRGBBlendFactor(destination_rgb_blend_factor: MTLBlendFactor) {
        _destinationRGBBlendFactorBacking = destination_rgb_blend_factor
    }

    private var _rgbBlendOperationBacking: MTLBlendOperation = MTLBlendOperation.Add

    open fun rgbBlendOperation(): MTLBlendOperation = _rgbBlendOperationBacking

    open fun setRgbBlendOperation(rgb_blend_operation: MTLBlendOperation) {
        _rgbBlendOperationBacking = rgb_blend_operation
    }

    private var _sourceAlphaBlendFactorBacking: MTLBlendFactor = MTLBlendFactor.One

    open fun sourceAlphaBlendFactor(): MTLBlendFactor = _sourceAlphaBlendFactorBacking

    open fun setSourceAlphaBlendFactor(source_alpha_blend_factor: MTLBlendFactor) {
        _sourceAlphaBlendFactorBacking = source_alpha_blend_factor
    }

    private var _destinationAlphaBlendFactorBacking: MTLBlendFactor = MTLBlendFactor.Zero

    open fun destinationAlphaBlendFactor(): MTLBlendFactor = _destinationAlphaBlendFactorBacking

    open fun setDestinationAlphaBlendFactor(destination_alpha_blend_factor: MTLBlendFactor) {
        _destinationAlphaBlendFactorBacking = destination_alpha_blend_factor
    }

    private var _alphaBlendOperationBacking: MTLBlendOperation = MTLBlendOperation.Add

    open fun alphaBlendOperation(): MTLBlendOperation = _alphaBlendOperationBacking

    open fun setAlphaBlendOperation(alpha_blend_operation: MTLBlendOperation) {
        _alphaBlendOperationBacking = alpha_blend_operation
    }

    private var _writeMaskBacking: MTLColorWriteMask = MTLColorWriteMask.All

    open fun writeMask(): MTLColorWriteMask = _writeMaskBacking

    open fun setWriteMask(write_mask: MTLColorWriteMask) {
        _writeMaskBacking = write_mask
    }

    override fun copy(): Any = this

    companion object {
        fun init(): MTLRenderPipelineColorAttachmentDescriptor =
            MTLRenderPipelineColorAttachmentDescriptor()

        fun new(): MTLRenderPipelineColorAttachmentDescriptor =
            MTLRenderPipelineColorAttachmentDescriptor()
    }
}

/**
 * Reflection information for a render pipeline.
 */
open class MTLRenderPipelineReflection :
    NSObject(),
    NSObjectProtocol {
    open fun vertexBindings(): NSArray<MTLBinding> = NSArray()

    open fun fragmentBindings(): NSArray<MTLBinding> = NSArray()

    open fun tileBindings(): NSArray<MTLBinding> = NSArray()

    open fun objectBindings(): NSArray<MTLBinding> = NSArray()

    open fun meshBindings(): NSArray<MTLBinding> = NSArray()

    open fun vertexArguments(): NSArray<MTLArgument>? = null

    open fun fragmentArguments(): NSArray<MTLArgument>? = null

    open fun tileArguments(): NSArray<MTLArgument>? = null

    companion object {
        fun init(): MTLRenderPipelineReflection = MTLRenderPipelineReflection()

        fun new(): MTLRenderPipelineReflection = MTLRenderPipelineReflection()
    }
}

/**
 * Array of render pipeline color attachment descriptors.
 */
open class MTLRenderPipelineColorAttachmentDescriptorArray :
    NSObject(),
    NSObjectProtocol {
    private val _indexedElements: MutableMap<NSUInteger, MTLRenderPipelineColorAttachmentDescriptor> = mutableMapOf()

    open fun objectAtIndexedSubscript(attachment_index: NSUInteger): MTLRenderPipelineColorAttachmentDescriptor =
        _indexedElements.getOrPut(attachment_index) { MTLRenderPipelineColorAttachmentDescriptor() }

    open fun setObject_atIndexedSubscript(
        attachment: MTLRenderPipelineColorAttachmentDescriptor?,
        attachment_index: NSUInteger,
    ) {
        if (attachment == null) {
            _indexedElements.remove(attachment_index)
        } else {
            _indexedElements[attachment_index] = attachment
        }
    }

    companion object {
        fun init(): MTLRenderPipelineColorAttachmentDescriptorArray =
            MTLRenderPipelineColorAttachmentDescriptorArray()

        fun new(): MTLRenderPipelineColorAttachmentDescriptorArray =
            MTLRenderPipelineColorAttachmentDescriptorArray()
    }
}

/**
 * Descriptor used to configure a render pipeline state.
 */
open class MTLRenderPipelineDescriptor :
    NSObject(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLRenderPipelineDescriptor

    private var _labelBacking: NSString? = null

    open fun label(): NSString? = _labelBacking

    open fun setLabel(label: NSString?) {
        _labelBacking = label
    }

    private var _vertexFunctionBacking: MTLFunction? = null

    open fun vertexFunction(): MTLFunction? = _vertexFunctionBacking

    open fun setVertexFunction(vertex_function: MTLFunction?) {
        _vertexFunctionBacking = vertex_function
    }

    private var _fragmentFunctionBacking: MTLFunction? = null

    open fun fragmentFunction(): MTLFunction? = _fragmentFunctionBacking

    open fun setFragmentFunction(fragment_function: MTLFunction?) {
        _fragmentFunctionBacking = fragment_function
    }

    private var _vertexDescriptorBacking: MTLVertexDescriptor? = null

    open fun vertexDescriptor(): MTLVertexDescriptor? = _vertexDescriptorBacking

    open fun setVertexDescriptor(vertex_descriptor: MTLVertexDescriptor?) {
        _vertexDescriptorBacking = vertex_descriptor
    }

    private var _sampleCountBacking: NSUInteger = 1uL

    open fun sampleCount(): NSUInteger = _sampleCountBacking

    open fun setSampleCount(sample_count: NSUInteger) {
        _sampleCountBacking = sample_count
    }

    private var _rasterSampleCountBacking: NSUInteger = 1uL

    open fun rasterSampleCount(): NSUInteger = _rasterSampleCountBacking

    open fun setRasterSampleCount(raster_sample_count: NSUInteger) {
        _rasterSampleCountBacking = raster_sample_count
    }

    private var _isAlphaToCoverageEnabledBacking: Boolean = false

    open fun isAlphaToCoverageEnabled(): Boolean = _isAlphaToCoverageEnabledBacking

    open fun setAlphaToCoverageEnabled(alpha_to_coverage_enabled: Boolean) {
        _isAlphaToCoverageEnabledBacking = alpha_to_coverage_enabled
    }

    private var _isAlphaToOneEnabledBacking: Boolean = false

    open fun isAlphaToOneEnabled(): Boolean = _isAlphaToOneEnabledBacking

    open fun setAlphaToOneEnabled(alpha_to_one_enabled: Boolean) {
        _isAlphaToOneEnabledBacking = alpha_to_one_enabled
    }

    private var _isRasterizationEnabledBacking: Boolean = true

    open fun isRasterizationEnabled(): Boolean = _isRasterizationEnabledBacking

    open fun setRasterizationEnabled(rasterization_enabled: Boolean) {
        _isRasterizationEnabledBacking = rasterization_enabled
    }

    private var _maxVertexAmplificationCountBacking: NSUInteger = 1uL

    open fun maxVertexAmplificationCount(): NSUInteger = _maxVertexAmplificationCountBacking

    open fun setMaxVertexAmplificationCount(max_vertex_amplification_count: NSUInteger) {
        _maxVertexAmplificationCountBacking = max_vertex_amplification_count
    }

    open fun colorAttachments(): MTLRenderPipelineColorAttachmentDescriptorArray =
        MTLRenderPipelineColorAttachmentDescriptorArray()

    private var _depthAttachmentPixelFormatBacking: MTLPixelFormat = MTLPixelFormat.Invalid

    open fun depthAttachmentPixelFormat(): MTLPixelFormat = _depthAttachmentPixelFormatBacking

    open fun setDepthAttachmentPixelFormat(depth_attachment_pixel_format: MTLPixelFormat) {
        _depthAttachmentPixelFormatBacking = depth_attachment_pixel_format
    }

    private var _stencilAttachmentPixelFormatBacking: MTLPixelFormat = MTLPixelFormat.Invalid

    open fun stencilAttachmentPixelFormat(): MTLPixelFormat = _stencilAttachmentPixelFormatBacking

    open fun setStencilAttachmentPixelFormat(stencil_attachment_pixel_format: MTLPixelFormat) {
        _stencilAttachmentPixelFormatBacking = stencil_attachment_pixel_format
    }

    private var _inputPrimitiveTopologyBacking: MTLPrimitiveTopologyClass = MTLPrimitiveTopologyClass.Unspecified

    open fun inputPrimitiveTopology(): MTLPrimitiveTopologyClass = _inputPrimitiveTopologyBacking

    open fun setInputPrimitiveTopology(input_primitive_topology: MTLPrimitiveTopologyClass) {
        _inputPrimitiveTopologyBacking = input_primitive_topology
    }

    private var _tessellationPartitionModeBacking: MTLTessellationPartitionMode = MTLTessellationPartitionMode.Pow2

    open fun tessellationPartitionMode(): MTLTessellationPartitionMode = _tessellationPartitionModeBacking

    open fun setTessellationPartitionMode(tessellation_partition_mode: MTLTessellationPartitionMode) {
        _tessellationPartitionModeBacking = tessellation_partition_mode
    }

    private var _maxTessellationFactorBacking: NSUInteger = 16uL

    open fun maxTessellationFactor(): NSUInteger = _maxTessellationFactorBacking

    open fun setMaxTessellationFactor(max_tessellation_factor: NSUInteger) {
        _maxTessellationFactorBacking = max_tessellation_factor
    }

    private var _isTessellationFactorScaleEnabledBacking: Boolean = false

    open fun isTessellationFactorScaleEnabled(): Boolean = _isTessellationFactorScaleEnabledBacking

    open fun setTessellationFactorScaleEnabled(tessellation_factor_scale_enabled: Boolean) {
        _isTessellationFactorScaleEnabledBacking = tessellation_factor_scale_enabled
    }

    private var _tessellationFactorFormatBacking: MTLTessellationFactorFormat = MTLTessellationFactorFormat.Half

    open fun tessellationFactorFormat(): MTLTessellationFactorFormat = _tessellationFactorFormatBacking

    open fun setTessellationFactorFormat(tessellation_factor_format: MTLTessellationFactorFormat) {
        _tessellationFactorFormatBacking = tessellation_factor_format
    }

    private var _tessellationControlPointIndexTypeBacking: MTLTessellationControlPointIndexType = MTLTessellationControlPointIndexType.None

    open fun tessellationControlPointIndexType(): MTLTessellationControlPointIndexType = _tessellationControlPointIndexTypeBacking

    open fun setTessellationControlPointIndexType(tessellation_control_point_index_type: MTLTessellationControlPointIndexType) {
        _tessellationControlPointIndexTypeBacking = tessellation_control_point_index_type
    }

    private var _tessellationFactorStepFunctionBacking: MTLTessellationFactorStepFunction = MTLTessellationFactorStepFunction.Constant

    open fun tessellationFactorStepFunction(): MTLTessellationFactorStepFunction = _tessellationFactorStepFunctionBacking

    open fun setTessellationFactorStepFunction(tessellation_factor_step_function: MTLTessellationFactorStepFunction) {
        _tessellationFactorStepFunctionBacking = tessellation_factor_step_function
    }

    private var _tessellationOutputWindingOrderBacking: MTLWinding = MTLWinding.Clockwise

    open fun tessellationOutputWindingOrder(): MTLWinding = _tessellationOutputWindingOrderBacking

    open fun setTessellationOutputWindingOrder(tessellation_output_winding_order: MTLWinding) {
        _tessellationOutputWindingOrderBacking = tessellation_output_winding_order
    }

    open fun vertexBuffers(): MTLPipelineBufferDescriptorArray = MTLPipelineBufferDescriptorArray()

    open fun fragmentBuffers(): MTLPipelineBufferDescriptorArray = MTLPipelineBufferDescriptorArray()

    private var _supportIndirectCommandBuffersBacking: Boolean = false

    open fun supportIndirectCommandBuffers(): Boolean = _supportIndirectCommandBuffersBacking

    open fun setSupportIndirectCommandBuffers(support_indirect_command_buffers: Boolean) {
        _supportIndirectCommandBuffersBacking = support_indirect_command_buffers
    }

    private var _binaryArchivesBacking: NSArray<MTLBinaryArchive>? = null

    open fun binaryArchives(): NSArray<MTLBinaryArchive>? = _binaryArchivesBacking

    open fun setBinaryArchives(binary_archives: NSArray<MTLBinaryArchive>?) {
        _binaryArchivesBacking = binary_archives
    }

    private var _vertexPreloadedLibrariesBacking: NSArray<MTLDynamicLibrary> = NSArray()

    open fun vertexPreloadedLibraries(): NSArray<MTLDynamicLibrary> = _vertexPreloadedLibrariesBacking

    open fun setVertexPreloadedLibraries(vertex_preloaded_libraries: NSArray<MTLDynamicLibrary>) {
        _vertexPreloadedLibrariesBacking = vertex_preloaded_libraries
    }

    private var _fragmentPreloadedLibrariesBacking: NSArray<MTLDynamicLibrary> = NSArray()

    open fun fragmentPreloadedLibraries(): NSArray<MTLDynamicLibrary> = _fragmentPreloadedLibrariesBacking

    open fun setFragmentPreloadedLibraries(fragment_preloaded_libraries: NSArray<MTLDynamicLibrary>) {
        _fragmentPreloadedLibrariesBacking = fragment_preloaded_libraries
    }

    private var _vertexLinkedFunctionsBacking: MTLLinkedFunctions = MTLLinkedFunctions()

    open fun vertexLinkedFunctions(): MTLLinkedFunctions = _vertexLinkedFunctionsBacking

    open fun setVertexLinkedFunctions(vertex_linked_functions: MTLLinkedFunctions?) {
        _vertexLinkedFunctionsBacking = vertex_linked_functions ?: MTLLinkedFunctions()
    }

    private var _fragmentLinkedFunctionsBacking: MTLLinkedFunctions = MTLLinkedFunctions()

    open fun fragmentLinkedFunctions(): MTLLinkedFunctions = _fragmentLinkedFunctionsBacking

    open fun setFragmentLinkedFunctions(fragment_linked_functions: MTLLinkedFunctions?) {
        _fragmentLinkedFunctionsBacking = fragment_linked_functions ?: MTLLinkedFunctions()
    }

    private var _supportAddingVertexBinaryFunctionsBacking: Boolean = false

    open fun supportAddingVertexBinaryFunctions(): Boolean = _supportAddingVertexBinaryFunctionsBacking

    open fun setSupportAddingVertexBinaryFunctions(support_adding_vertex_binary_functions: Boolean) {
        _supportAddingVertexBinaryFunctionsBacking = support_adding_vertex_binary_functions
    }

    private var _supportAddingFragmentBinaryFunctionsBacking: Boolean = false

    open fun supportAddingFragmentBinaryFunctions(): Boolean = _supportAddingFragmentBinaryFunctionsBacking

    open fun setSupportAddingFragmentBinaryFunctions(support_adding_fragment_binary_functions: Boolean) {
        _supportAddingFragmentBinaryFunctionsBacking = support_adding_fragment_binary_functions
    }

    private var _maxVertexCallStackDepthBacking: NSUInteger = 1uL

    open fun maxVertexCallStackDepth(): NSUInteger = _maxVertexCallStackDepthBacking

    open fun setMaxVertexCallStackDepth(max_vertex_call_stack_depth: NSUInteger) {
        _maxVertexCallStackDepthBacking = max_vertex_call_stack_depth
    }

    private var _maxFragmentCallStackDepthBacking: NSUInteger = 1uL

    open fun maxFragmentCallStackDepth(): NSUInteger = _maxFragmentCallStackDepthBacking

    open fun setMaxFragmentCallStackDepth(max_fragment_call_stack_depth: NSUInteger) {
        _maxFragmentCallStackDepthBacking = max_fragment_call_stack_depth
    }

    open fun reset() {}

    private var _shaderValidationBacking: MTLShaderValidation = MTLShaderValidation.Default

    open fun shaderValidation(): MTLShaderValidation = _shaderValidationBacking

    open fun setShaderValidation(shader_validation: MTLShaderValidation) {
        _shaderValidationBacking = shader_validation
    }

    override fun copy(): Any = this

    companion object {
        fun default_retained(): MTLRenderPipelineDescriptor = new()

        fun init(): MTLRenderPipelineDescriptor = MTLRenderPipelineDescriptor()

        fun new(): MTLRenderPipelineDescriptor = MTLRenderPipelineDescriptor()
    }
}

/**
 * Descriptor for additional binary functions in render pipeline states.
 */
open class MTLRenderPipelineFunctionsDescriptor :
    NSObject(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLRenderPipelineFunctionsDescriptor

    private var _vertexAdditionalBinaryFunctionsBacking: NSArray<MTLFunction>? = null

    open fun vertexAdditionalBinaryFunctions(): NSArray<MTLFunction>? = _vertexAdditionalBinaryFunctionsBacking

    open fun setVertexAdditionalBinaryFunctions(vertex_additional_binary_functions: NSArray<MTLFunction>?) {
        _vertexAdditionalBinaryFunctionsBacking = vertex_additional_binary_functions
    }

    private var _fragmentAdditionalBinaryFunctionsBacking: NSArray<MTLFunction>? = null

    open fun fragmentAdditionalBinaryFunctions(): NSArray<MTLFunction>? = _fragmentAdditionalBinaryFunctionsBacking

    open fun setFragmentAdditionalBinaryFunctions(fragment_additional_binary_functions: NSArray<MTLFunction>?) {
        _fragmentAdditionalBinaryFunctionsBacking = fragment_additional_binary_functions
    }

    private var _tileAdditionalBinaryFunctionsBacking: NSArray<MTLFunction>? = null

    open fun tileAdditionalBinaryFunctions(): NSArray<MTLFunction>? = _tileAdditionalBinaryFunctionsBacking

    open fun setTileAdditionalBinaryFunctions(tile_additional_binary_functions: NSArray<MTLFunction>?) {
        _tileAdditionalBinaryFunctionsBacking = tile_additional_binary_functions
    }

    override fun copy(): Any = this

    companion object {
        fun init(): MTLRenderPipelineFunctionsDescriptor = MTLRenderPipelineFunctionsDescriptor()

        fun new(): MTLRenderPipelineFunctionsDescriptor = MTLRenderPipelineFunctionsDescriptor()
    }
}

/**
 * Protocol representing a compiled render pipeline state.
 */
interface MTLRenderPipelineState : NSObjectProtocol {
    fun label(): NSString? = null

    fun device(): MTLDevice

    fun maxTotalThreadsPerThreadgroup(): NSUInteger = 0uL

    fun threadgroupSizeMatchesTileSize(): Boolean = false

    fun imageblockSampleLength(): NSUInteger = 0uL

    fun imageblockMemoryLengthForDimensions(imageblock_dimensions: MTLSize): NSUInteger = 0uL

    fun supportIndirectCommandBuffers(): Boolean = false

    fun maxTotalThreadsPerObjectThreadgroup(): NSUInteger = 0uL

    fun maxTotalThreadsPerMeshThreadgroup(): NSUInteger = 0uL

    fun objectThreadExecutionWidth(): NSUInteger = 0uL

    fun meshThreadExecutionWidth(): NSUInteger = 0uL

    fun maxTotalThreadgroupsPerMeshGrid(): NSUInteger = 0uL

    fun gpuResourceID(): MTLResourceID = MTLResourceID()

    fun functionHandleWithFunction_stage(
        function: MTLFunction,
        stage: MTLRenderStages,
    ): MTLFunctionHandle? = null

    fun newVisibleFunctionTableWithDescriptor_stage(
        descriptor: MTLVisibleFunctionTableDescriptor,
        stage: MTLRenderStages,
    ): MTLVisibleFunctionTable? = null

    fun newIntersectionFunctionTableWithDescriptor_stage(
        descriptor: MTLIntersectionFunctionTableDescriptor,
        stage: MTLRenderStages,
    ): MTLIntersectionFunctionTable? = null

    fun newRenderPipelineStateWithAdditionalBinaryFunctions_error(
        additional_binary_functions: MTLRenderPipelineFunctionsDescriptor,
    ): MTLRenderPipelineState? = null

    fun shaderValidation(): MTLShaderValidation = MTLShaderValidation.Default
}

/**
 * Tile render pipeline color attachment descriptor.
 */
open class MTLTileRenderPipelineColorAttachmentDescriptor :
    NSObject(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLTileRenderPipelineColorAttachmentDescriptor

    private var _pixelFormatBacking: MTLPixelFormat = MTLPixelFormat.Invalid

    open fun pixelFormat(): MTLPixelFormat = _pixelFormatBacking

    open fun setPixelFormat(pixel_format: MTLPixelFormat) {
        _pixelFormatBacking = pixel_format
    }

    override fun copy(): Any = this

    companion object {
        fun init(): MTLTileRenderPipelineColorAttachmentDescriptor =
            MTLTileRenderPipelineColorAttachmentDescriptor()

        fun new(): MTLTileRenderPipelineColorAttachmentDescriptor =
            MTLTileRenderPipelineColorAttachmentDescriptor()
    }
}

/**
 * Array of tile render pipeline color attachment descriptors.
 */
open class MTLTileRenderPipelineColorAttachmentDescriptorArray :
    NSObject(),
    NSObjectProtocol {
    private val _indexedElements: MutableMap<NSUInteger, MTLTileRenderPipelineColorAttachmentDescriptor> = mutableMapOf()

    open fun objectAtIndexedSubscript(attachment_index: NSUInteger): MTLTileRenderPipelineColorAttachmentDescriptor =
        _indexedElements.getOrPut(attachment_index) { MTLTileRenderPipelineColorAttachmentDescriptor() }

    open fun setObject_atIndexedSubscript(
        attachment: MTLTileRenderPipelineColorAttachmentDescriptor,
        attachment_index: NSUInteger,
    ) {
        _indexedElements[attachment_index] = attachment
    }

    companion object {
        fun init(): MTLTileRenderPipelineColorAttachmentDescriptorArray =
            MTLTileRenderPipelineColorAttachmentDescriptorArray()

        fun new(): MTLTileRenderPipelineColorAttachmentDescriptorArray =
            MTLTileRenderPipelineColorAttachmentDescriptorArray()
    }
}

/**
 * Descriptor used to configure a tile render pipeline state.
 */
open class MTLTileRenderPipelineDescriptor :
    NSObject(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLTileRenderPipelineDescriptor

    private var _labelBacking: NSString? = null

    open fun label(): NSString? = _labelBacking

    open fun setLabel(label: NSString?) {
        _labelBacking = label
    }

    private var _tileFunctionBacking: MTLFunction? = null

    open fun tileFunction(): MTLFunction? = _tileFunctionBacking

    open fun setTileFunction(tile_function: MTLFunction) {
        _tileFunctionBacking = tile_function
    }

    private var _rasterSampleCountBacking: NSUInteger = 1uL

    open fun rasterSampleCount(): NSUInteger = _rasterSampleCountBacking

    open fun setRasterSampleCount(raster_sample_count: NSUInteger) {
        _rasterSampleCountBacking = raster_sample_count
    }

    open fun colorAttachments(): MTLTileRenderPipelineColorAttachmentDescriptorArray =
        MTLTileRenderPipelineColorAttachmentDescriptorArray()

    private var _threadgroupSizeMatchesTileSizeBacking: Boolean = false

    open fun threadgroupSizeMatchesTileSize(): Boolean = _threadgroupSizeMatchesTileSizeBacking

    open fun setThreadgroupSizeMatchesTileSize(threadgroup_size_matches_tile_size: Boolean) {
        _threadgroupSizeMatchesTileSizeBacking = threadgroup_size_matches_tile_size
    }

    open fun tileBuffers(): MTLPipelineBufferDescriptorArray = MTLPipelineBufferDescriptorArray()

    private var _maxTotalThreadsPerThreadgroupBacking: NSUInteger = 0uL

    open fun maxTotalThreadsPerThreadgroup(): NSUInteger = _maxTotalThreadsPerThreadgroupBacking

    open fun setMaxTotalThreadsPerThreadgroup(max_total_threads_per_threadgroup: NSUInteger) {
        _maxTotalThreadsPerThreadgroupBacking = max_total_threads_per_threadgroup
    }

    private var _binaryArchivesBacking: NSArray<MTLBinaryArchive>? = null

    open fun binaryArchives(): NSArray<MTLBinaryArchive>? = _binaryArchivesBacking

    open fun setBinaryArchives(binary_archives: NSArray<MTLBinaryArchive>?) {
        _binaryArchivesBacking = binary_archives
    }

    private var _preloadedLibrariesBacking: NSArray<MTLDynamicLibrary> = NSArray()

    open fun preloadedLibraries(): NSArray<MTLDynamicLibrary> = _preloadedLibrariesBacking

    open fun setPreloadedLibraries(preloaded_libraries: NSArray<MTLDynamicLibrary>) {
        _preloadedLibrariesBacking = preloaded_libraries
    }

    private var _linkedFunctionsBacking: MTLLinkedFunctions = MTLLinkedFunctions()

    open fun linkedFunctions(): MTLLinkedFunctions = _linkedFunctionsBacking

    open fun setLinkedFunctions(linked_functions: MTLLinkedFunctions?) {
        _linkedFunctionsBacking = linked_functions ?: MTLLinkedFunctions()
    }

    private var _supportAddingBinaryFunctionsBacking: Boolean = false

    open fun supportAddingBinaryFunctions(): Boolean = _supportAddingBinaryFunctionsBacking

    open fun setSupportAddingBinaryFunctions(support_adding_binary_functions: Boolean) {
        _supportAddingBinaryFunctionsBacking = support_adding_binary_functions
    }

    private var _maxCallStackDepthBacking: NSUInteger = 1uL

    open fun maxCallStackDepth(): NSUInteger = _maxCallStackDepthBacking

    open fun setMaxCallStackDepth(max_call_stack_depth: NSUInteger) {
        _maxCallStackDepthBacking = max_call_stack_depth
    }

    open fun reset() {}

    private var _shaderValidationBacking: MTLShaderValidation = MTLShaderValidation.Default

    open fun shaderValidation(): MTLShaderValidation = _shaderValidationBacking

    open fun setShaderValidation(shader_validation: MTLShaderValidation) {
        _shaderValidationBacking = shader_validation
    }

    override fun copy(): Any = this

    companion object {
        fun init(): MTLTileRenderPipelineDescriptor = MTLTileRenderPipelineDescriptor()

        fun new(): MTLTileRenderPipelineDescriptor = MTLTileRenderPipelineDescriptor()
    }
}

/**
 * Descriptor used to configure a mesh render pipeline state.
 */
open class MTLMeshRenderPipelineDescriptor :
    NSObject(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLMeshRenderPipelineDescriptor

    private var _labelBacking: NSString? = null

    open fun label(): NSString? = _labelBacking

    open fun setLabel(label: NSString?) {
        _labelBacking = label
    }

    private var _objectFunctionBacking: MTLFunction? = null

    open fun objectFunction(): MTLFunction? = _objectFunctionBacking

    open fun setObjectFunction(object_function: MTLFunction?) {
        _objectFunctionBacking = object_function
    }

    private var _meshFunctionBacking: MTLFunction? = null

    open fun meshFunction(): MTLFunction? = _meshFunctionBacking

    open fun setMeshFunction(mesh_function: MTLFunction?) {
        _meshFunctionBacking = mesh_function
    }

    private var _fragmentFunctionBacking: MTLFunction? = null

    open fun fragmentFunction(): MTLFunction? = _fragmentFunctionBacking

    open fun setFragmentFunction(fragment_function: MTLFunction?) {
        _fragmentFunctionBacking = fragment_function
    }

    private var _maxTotalThreadsPerObjectThreadgroupBacking: NSUInteger = 0uL

    open fun maxTotalThreadsPerObjectThreadgroup(): NSUInteger = _maxTotalThreadsPerObjectThreadgroupBacking

    open fun setMaxTotalThreadsPerObjectThreadgroup(max_total_threads_per_object_threadgroup: NSUInteger) {
        _maxTotalThreadsPerObjectThreadgroupBacking = max_total_threads_per_object_threadgroup
    }

    private var _maxTotalThreadsPerMeshThreadgroupBacking: NSUInteger = 0uL

    open fun maxTotalThreadsPerMeshThreadgroup(): NSUInteger = _maxTotalThreadsPerMeshThreadgroupBacking

    open fun setMaxTotalThreadsPerMeshThreadgroup(max_total_threads_per_mesh_threadgroup: NSUInteger) {
        _maxTotalThreadsPerMeshThreadgroupBacking = max_total_threads_per_mesh_threadgroup
    }

    private var _objectThreadgroupSizeIsMultipleOfThreadExecutionWidthBacking: Boolean = false

    open fun objectThreadgroupSizeIsMultipleOfThreadExecutionWidth(): Boolean = _objectThreadgroupSizeIsMultipleOfThreadExecutionWidthBacking

    open fun setObjectThreadgroupSizeIsMultipleOfThreadExecutionWidth(object_threadgroup_size_is_multiple_of_thread_execution_width: Boolean) {
        _objectThreadgroupSizeIsMultipleOfThreadExecutionWidthBacking = object_threadgroup_size_is_multiple_of_thread_execution_width
    }

    private var _meshThreadgroupSizeIsMultipleOfThreadExecutionWidthBacking: Boolean = false

    open fun meshThreadgroupSizeIsMultipleOfThreadExecutionWidth(): Boolean = _meshThreadgroupSizeIsMultipleOfThreadExecutionWidthBacking

    open fun setMeshThreadgroupSizeIsMultipleOfThreadExecutionWidth(mesh_threadgroup_size_is_multiple_of_thread_execution_width: Boolean) {
        _meshThreadgroupSizeIsMultipleOfThreadExecutionWidthBacking = mesh_threadgroup_size_is_multiple_of_thread_execution_width
    }

    private var _payloadMemoryLengthBacking: NSUInteger = 0uL

    open fun payloadMemoryLength(): NSUInteger = _payloadMemoryLengthBacking

    open fun setPayloadMemoryLength(payload_memory_length: NSUInteger) {
        _payloadMemoryLengthBacking = payload_memory_length
    }

    private var _maxTotalThreadgroupsPerMeshGridBacking: NSUInteger = 0uL

    open fun maxTotalThreadgroupsPerMeshGrid(): NSUInteger = _maxTotalThreadgroupsPerMeshGridBacking

    open fun setMaxTotalThreadgroupsPerMeshGrid(max_total_threadgroups_per_mesh_grid: NSUInteger) {
        _maxTotalThreadgroupsPerMeshGridBacking = max_total_threadgroups_per_mesh_grid
    }

    open fun objectBuffers(): MTLPipelineBufferDescriptorArray = MTLPipelineBufferDescriptorArray()

    open fun meshBuffers(): MTLPipelineBufferDescriptorArray = MTLPipelineBufferDescriptorArray()

    open fun fragmentBuffers(): MTLPipelineBufferDescriptorArray = MTLPipelineBufferDescriptorArray()

    private var _rasterSampleCountBacking: NSUInteger = 1uL

    open fun rasterSampleCount(): NSUInteger = _rasterSampleCountBacking

    open fun setRasterSampleCount(raster_sample_count: NSUInteger) {
        _rasterSampleCountBacking = raster_sample_count
    }

    private var _isAlphaToCoverageEnabledBacking: Boolean = false

    open fun isAlphaToCoverageEnabled(): Boolean = _isAlphaToCoverageEnabledBacking

    open fun setAlphaToCoverageEnabled(alpha_to_coverage_enabled: Boolean) {
        _isAlphaToCoverageEnabledBacking = alpha_to_coverage_enabled
    }

    private var _isAlphaToOneEnabledBacking: Boolean = false

    open fun isAlphaToOneEnabled(): Boolean = _isAlphaToOneEnabledBacking

    open fun setAlphaToOneEnabled(alpha_to_one_enabled: Boolean) {
        _isAlphaToOneEnabledBacking = alpha_to_one_enabled
    }

    private var _isRasterizationEnabledBacking: Boolean = true

    open fun isRasterizationEnabled(): Boolean = _isRasterizationEnabledBacking

    open fun setRasterizationEnabled(rasterization_enabled: Boolean) {
        _isRasterizationEnabledBacking = rasterization_enabled
    }

    private var _maxVertexAmplificationCountBacking: NSUInteger = 1uL

    open fun maxVertexAmplificationCount(): NSUInteger = _maxVertexAmplificationCountBacking

    open fun setMaxVertexAmplificationCount(max_vertex_amplification_count: NSUInteger) {
        _maxVertexAmplificationCountBacking = max_vertex_amplification_count
    }

    open fun colorAttachments(): MTLRenderPipelineColorAttachmentDescriptorArray =
        MTLRenderPipelineColorAttachmentDescriptorArray()

    private var _depthAttachmentPixelFormatBacking: MTLPixelFormat = MTLPixelFormat.Invalid

    open fun depthAttachmentPixelFormat(): MTLPixelFormat = _depthAttachmentPixelFormatBacking

    open fun setDepthAttachmentPixelFormat(depth_attachment_pixel_format: MTLPixelFormat) {
        _depthAttachmentPixelFormatBacking = depth_attachment_pixel_format
    }

    private var _stencilAttachmentPixelFormatBacking: MTLPixelFormat = MTLPixelFormat.Invalid

    open fun stencilAttachmentPixelFormat(): MTLPixelFormat = _stencilAttachmentPixelFormatBacking

    open fun setStencilAttachmentPixelFormat(stencil_attachment_pixel_format: MTLPixelFormat) {
        _stencilAttachmentPixelFormatBacking = stencil_attachment_pixel_format
    }

    private var _supportIndirectCommandBuffersBacking: Boolean = false

    open fun supportIndirectCommandBuffers(): Boolean = _supportIndirectCommandBuffersBacking

    open fun setSupportIndirectCommandBuffers(support_indirect_command_buffers: Boolean) {
        _supportIndirectCommandBuffersBacking = support_indirect_command_buffers
    }

    private var _binaryArchivesBacking: NSArray<MTLBinaryArchive>? = null

    open fun binaryArchives(): NSArray<MTLBinaryArchive>? = _binaryArchivesBacking

    open fun setBinaryArchives(binary_archives: NSArray<MTLBinaryArchive>?) {
        _binaryArchivesBacking = binary_archives
    }

    private var _objectLinkedFunctionsBacking: MTLLinkedFunctions = MTLLinkedFunctions()

    open fun objectLinkedFunctions(): MTLLinkedFunctions = _objectLinkedFunctionsBacking

    open fun setObjectLinkedFunctions(object_linked_functions: MTLLinkedFunctions?) {
        _objectLinkedFunctionsBacking = object_linked_functions ?: MTLLinkedFunctions()
    }

    private var _meshLinkedFunctionsBacking: MTLLinkedFunctions = MTLLinkedFunctions()

    open fun meshLinkedFunctions(): MTLLinkedFunctions = _meshLinkedFunctionsBacking

    open fun setMeshLinkedFunctions(mesh_linked_functions: MTLLinkedFunctions?) {
        _meshLinkedFunctionsBacking = mesh_linked_functions ?: MTLLinkedFunctions()
    }

    private var _fragmentLinkedFunctionsBacking: MTLLinkedFunctions = MTLLinkedFunctions()

    open fun fragmentLinkedFunctions(): MTLLinkedFunctions = _fragmentLinkedFunctionsBacking

    open fun setFragmentLinkedFunctions(fragment_linked_functions: MTLLinkedFunctions?) {
        _fragmentLinkedFunctionsBacking = fragment_linked_functions ?: MTLLinkedFunctions()
    }

    open fun reset() {}

    private var _shaderValidationBacking: MTLShaderValidation = MTLShaderValidation.Default

    open fun shaderValidation(): MTLShaderValidation = _shaderValidationBacking

    open fun setShaderValidation(shader_validation: MTLShaderValidation) {
        _shaderValidationBacking = shader_validation
    }

    override fun copy(): Any = this

    companion object {
        fun init(): MTLMeshRenderPipelineDescriptor = MTLMeshRenderPipelineDescriptor()

        fun new(): MTLMeshRenderPipelineDescriptor = MTLMeshRenderPipelineDescriptor()
    }
}
