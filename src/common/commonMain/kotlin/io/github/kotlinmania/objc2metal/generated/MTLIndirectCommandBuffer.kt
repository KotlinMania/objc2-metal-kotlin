// port-lint: source generated/MTLIndirectCommandBuffer.rs
package io.github.kotlinmania.objc2metal.generated

import io.github.kotlinmania.objc2foundation.NSCopying
import io.github.kotlinmania.objc2foundation.NSObject
import io.github.kotlinmania.objc2foundation.NSObjectProtocol
import io.github.kotlinmania.objc2foundation.NSRange
import io.github.kotlinmania.objc2foundation.NSUInteger

/**
 * A bitfield of commands that may be performed indirectly.
 */
data class MTLIndirectCommandType(
    val rawValue: NSUInteger = 0uL,
) {
    companion object {
        val Draw = MTLIndirectCommandType(1uL shl 0)
        val DrawIndexed = MTLIndirectCommandType(1uL shl 1)
        val DrawPatches = MTLIndirectCommandType(1uL shl 2)
        val DrawIndexedPatches = MTLIndirectCommandType(1uL shl 3)
        val ConcurrentDispatch = MTLIndirectCommandType(1uL shl 5)
        val ConcurrentDispatchThreads = MTLIndirectCommandType(1uL shl 6)
        val DrawMeshThreadgroups = MTLIndirectCommandType(1uL shl 7)
        val DrawMeshThreads = MTLIndirectCommandType(1uL shl 8)

        const val ENCODING: String = "Q"
        const val ENCODING_REF: String = "^Q"
    }
}

/**
 * Execution range for an indirect command buffer.
 */
data class MTLIndirectCommandBufferExecutionRange(
    val location: UInt = 0u,
    val length: UInt = 0u,
) {
    companion object {
        const val ENCODING: String = "{?=II}"
        const val ENCODING_REF: String = "^{?=II}"

        fun MTLIndirectCommandBufferExecutionRangeMake(
            location: UInt,
            length: UInt,
        ): MTLIndirectCommandBufferExecutionRange = MTLIndirectCommandBufferExecutionRange(location, length)
    }
}

/**
 * Descriptor for an indirect command buffer.
 */
open class MTLIndirectCommandBufferDescriptor :
    NSObject(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLIndirectCommandBufferDescriptor

    private var _commandTypesBacking: MTLIndirectCommandType = MTLIndirectCommandType(0uL)

    open fun commandTypes(): MTLIndirectCommandType = _commandTypesBacking

    open fun setCommandTypes(command_types: MTLIndirectCommandType) {
        _commandTypesBacking = command_types
    }

    private var _inheritPipelineStateBacking: Boolean = false

    open fun inheritPipelineState(): Boolean = _inheritPipelineStateBacking

    open fun setInheritPipelineState(inherit_pipeline_state: Boolean) {
        _inheritPipelineStateBacking = inherit_pipeline_state
    }

    private var _inheritBuffersBacking: Boolean = false

    open fun inheritBuffers(): Boolean = _inheritBuffersBacking

    open fun setInheritBuffers(inherit_buffers: Boolean) {
        _inheritBuffersBacking = inherit_buffers
    }

    private var _maxVertexBufferBindCountBacking: NSUInteger = 0uL

    open fun maxVertexBufferBindCount(): NSUInteger = _maxVertexBufferBindCountBacking

    open fun setMaxVertexBufferBindCount(max_vertex_buffer_bind_count: NSUInteger) {
        _maxVertexBufferBindCountBacking = max_vertex_buffer_bind_count
    }

    private var _maxFragmentBufferBindCountBacking: NSUInteger = 0uL

    open fun maxFragmentBufferBindCount(): NSUInteger = _maxFragmentBufferBindCountBacking

    open fun setMaxFragmentBufferBindCount(max_fragment_buffer_bind_count: NSUInteger) {
        _maxFragmentBufferBindCountBacking = max_fragment_buffer_bind_count
    }

    private var _maxKernelBufferBindCountBacking: NSUInteger = 0uL

    open fun maxKernelBufferBindCount(): NSUInteger = _maxKernelBufferBindCountBacking

    open fun setMaxKernelBufferBindCount(max_kernel_buffer_bind_count: NSUInteger) {
        _maxKernelBufferBindCountBacking = max_kernel_buffer_bind_count
    }

    private var _maxKernelThreadgroupMemoryBindCountBacking: NSUInteger = 31uL

    open fun maxKernelThreadgroupMemoryBindCount(): NSUInteger = _maxKernelThreadgroupMemoryBindCountBacking

    open fun setMaxKernelThreadgroupMemoryBindCount(max_kernel_threadgroup_memory_bind_count: NSUInteger) {
        _maxKernelThreadgroupMemoryBindCountBacking = max_kernel_threadgroup_memory_bind_count
    }

    private var _maxObjectBufferBindCountBacking: NSUInteger = 0uL

    open fun maxObjectBufferBindCount(): NSUInteger = _maxObjectBufferBindCountBacking

    open fun setMaxObjectBufferBindCount(max_object_buffer_bind_count: NSUInteger) {
        _maxObjectBufferBindCountBacking = max_object_buffer_bind_count
    }

    private var _maxMeshBufferBindCountBacking: NSUInteger = 0uL

    open fun maxMeshBufferBindCount(): NSUInteger = _maxMeshBufferBindCountBacking

    open fun setMaxMeshBufferBindCount(max_mesh_buffer_bind_count: NSUInteger) {
        _maxMeshBufferBindCountBacking = max_mesh_buffer_bind_count
    }

    private var _maxObjectThreadgroupMemoryBindCountBacking: NSUInteger = 0uL

    open fun maxObjectThreadgroupMemoryBindCount(): NSUInteger = _maxObjectThreadgroupMemoryBindCountBacking

    open fun setMaxObjectThreadgroupMemoryBindCount(max_object_threadgroup_memory_bind_count: NSUInteger) {
        _maxObjectThreadgroupMemoryBindCountBacking = max_object_threadgroup_memory_bind_count
    }

    private var _supportRayTracingBacking: Boolean = false

    open fun supportRayTracing(): Boolean = _supportRayTracingBacking

    open fun setSupportRayTracing(support_ray_tracing: Boolean) {
        _supportRayTracingBacking = support_ray_tracing
    }

    private var _supportDynamicAttributeStrideBacking: Boolean = false

    open fun supportDynamicAttributeStride(): Boolean = _supportDynamicAttributeStrideBacking

    open fun setSupportDynamicAttributeStride(support_dynamic_attribute_stride: Boolean) {
        _supportDynamicAttributeStrideBacking = support_dynamic_attribute_stride
    }

    override fun copy(): Any = this

    companion object {
        fun init(): MTLIndirectCommandBufferDescriptor = MTLIndirectCommandBufferDescriptor()

        fun new(): MTLIndirectCommandBufferDescriptor = MTLIndirectCommandBufferDescriptor()
    }
}

/**
 * Protocol for indirect command buffers.
 */
interface MTLIndirectCommandBuffer : MTLResource {
    fun size(): NSUInteger

    fun gpuResourceID(): MTLResourceID

    fun resetWithRange(range: NSRange)

    fun indirectRenderCommandAtIndex(command_index: NSUInteger): MTLIndirectRenderCommand

    fun indirectComputeCommandAtIndex(command_index: NSUInteger): MTLIndirectComputeCommand
}
