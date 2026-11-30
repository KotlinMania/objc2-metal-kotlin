@file:OptIn(kotlinx.cinterop.BetaInteropApi::class, kotlinx.cinterop.ExperimentalForeignApi::class)

package io.github.kotlinmania.objc2metal

import io.github.kotlinmania.objc2foundation.NSArray
import io.github.kotlinmania.objc2foundation.NSDictionary
import io.github.kotlinmania.objc2foundation.NSError
import io.github.kotlinmania.objc2foundation.NSInteger
import io.github.kotlinmania.objc2foundation.NSObject
import io.github.kotlinmania.objc2foundation.NSRange
import io.github.kotlinmania.objc2foundation.NSString
import io.github.kotlinmania.objc2foundation.NSUInteger
import io.github.kotlinmania.objc2foundation.generated.NSURL
import io.github.kotlinmania.objc2metal.generated.MTLArgumentBuffersTier
import io.github.kotlinmania.objc2metal.generated.MTLBinaryArchive
import io.github.kotlinmania.objc2metal.generated.MTLBinaryArchiveDescriptor
import io.github.kotlinmania.objc2metal.generated.MTLBinaryArchiveDomain
import io.github.kotlinmania.objc2metal.generated.MTLBlitCommandEncoder
import io.github.kotlinmania.objc2metal.generated.MTLBlitOption
import io.github.kotlinmania.objc2metal.generated.MTLBuffer
import io.github.kotlinmania.objc2metal.generated.MTLCPUCacheMode
import io.github.kotlinmania.objc2metal.generated.MTLCommandBuffer
import io.github.kotlinmania.objc2metal.generated.MTLCommandBufferHandler
import io.github.kotlinmania.objc2metal.generated.MTLCommandBufferStatus
import io.github.kotlinmania.objc2metal.generated.MTLCommandQueue
import io.github.kotlinmania.objc2metal.generated.MTLCommandQueueDescriptor
import io.github.kotlinmania.objc2metal.generated.MTLCompileOptions
import io.github.kotlinmania.objc2metal.generated.MTLComputeCommandEncoder
import io.github.kotlinmania.objc2metal.generated.MTLComputePipelineState
import io.github.kotlinmania.objc2metal.generated.MTLDevice
import io.github.kotlinmania.objc2metal.generated.MTLDeviceLocation
import io.github.kotlinmania.objc2metal.generated.MTLDispatchType
import io.github.kotlinmania.objc2metal.generated.MTLFunction
import io.github.kotlinmania.objc2metal.generated.MTLFunctionConstant
import io.github.kotlinmania.objc2metal.generated.MTLFunctionConstantValues
import io.github.kotlinmania.objc2metal.generated.MTLFunctionType
import io.github.kotlinmania.objc2metal.generated.MTLHazardTrackingMode
import io.github.kotlinmania.objc2metal.generated.MTLHeap
import io.github.kotlinmania.objc2metal.generated.MTLLibrary
import io.github.kotlinmania.objc2metal.generated.MTLLibraryType
import io.github.kotlinmania.objc2metal.generated.MTLOrigin
import io.github.kotlinmania.objc2metal.generated.MTLPatchType
import io.github.kotlinmania.objc2metal.generated.MTLPurgeableState
import io.github.kotlinmania.objc2metal.generated.MTLReadWriteTextureTier
import io.github.kotlinmania.objc2metal.generated.MTLRegion
import io.github.kotlinmania.objc2metal.generated.MTLRenderCommandEncoder
import io.github.kotlinmania.objc2metal.generated.MTLRenderPassDescriptor
import io.github.kotlinmania.objc2metal.generated.MTLResource
import io.github.kotlinmania.objc2metal.generated.MTLResourceOptions
import io.github.kotlinmania.objc2metal.generated.MTLResourceUsage
import io.github.kotlinmania.objc2metal.generated.MTLSize
import io.github.kotlinmania.objc2metal.generated.MTLStorageMode
import io.github.kotlinmania.objc2metal.generated.MTLTexture
import io.github.kotlinmania.objc2metal.generated.MTLTextureDescriptor
import io.github.kotlinmania.objc2metal.generated.MTLVertexAttribute
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.nonnull.NonNull
import io.github.kotlinmania.rustlang.core.result.Result
import kotlinx.cinterop.ObjCObjectVar
import kotlinx.cinterop.alloc
import kotlinx.cinterop.memScoped
import kotlinx.cinterop.ptr
import kotlinx.cinterop.useContents
import kotlinx.cinterop.value
import platform.Foundation.NSMakeRange

internal actual fun appleCreateSystemDefaultDevice(): MTLDevice? {
    val raw = platform.Metal.MTLCreateSystemDefaultDevice() ?: return null
    return AppleMTLDevice(raw)
}

internal expect fun appleOsIsLowPower(raw: platform.Metal.MTLDeviceProtocol): Boolean

internal expect fun appleOsIsHeadless(raw: platform.Metal.MTLDeviceProtocol): Boolean

internal expect fun appleOsIsRemovable(raw: platform.Metal.MTLDeviceProtocol): Boolean

internal expect fun appleOsLocation(raw: platform.Metal.MTLDeviceProtocol): MTLDeviceLocation

internal expect fun appleOsLocationNumber(raw: platform.Metal.MTLDeviceProtocol): NSUInteger

internal expect fun appleOsMaxTransferRate(raw: platform.Metal.MTLDeviceProtocol): ULong

internal expect fun appleOsDepth24Stencil8Supported(raw: platform.Metal.MTLDeviceProtocol): Boolean

internal expect fun appleOsBcTextureCompressionSupported(raw: platform.Metal.MTLDeviceProtocol): Boolean

internal expect fun appleOsBufferDidModifyRange(raw: platform.Metal.MTLBufferProtocol, location: NSUInteger, length: NSUInteger)

internal fun platform.Foundation.NSError?.toObjc2Error(fallbackDomain: NSString): NSError {
    if (this == null) {
        return NSError(domain = NSString("__objc2.missingError"), code = 0L)
    }
    val dom = domain ?: fallbackDomain.rawString
    return NSError(domain = NSString(dom), code = code)
}

internal class AppleMTLDevice(
    internal val raw: platform.Metal.MTLDeviceProtocol,
) : NSObject(),
    MTLDevice {
    override fun name(): NSString = NSString(raw.name)

    override fun registryID(): ULong = raw.registryID

    override fun isLowPower(): Boolean = appleOsIsLowPower(raw)

    override fun isHeadless(): Boolean = appleOsIsHeadless(raw)

    override fun isRemovable(): Boolean = appleOsIsRemovable(raw)

    override fun hasUnifiedMemory(): Boolean = raw.hasUnifiedMemory

    override fun recommendedMaxWorkingSetSize(): ULong = raw.recommendedMaxWorkingSetSize

    override fun location(): MTLDeviceLocation = appleOsLocation(raw)

    override fun locationNumber(): NSUInteger = appleOsLocationNumber(raw)

    override fun maxTransferRate(): ULong = appleOsMaxTransferRate(raw)

    override fun isDepth24Stencil8PixelFormatSupported(): Boolean = appleOsDepth24Stencil8Supported(raw)

    override fun readWriteTextureSupport(): MTLReadWriteTextureTier =
        MTLReadWriteTextureTier(raw.readWriteTextureSupport)

    override fun argumentBuffersSupport(): MTLArgumentBuffersTier =
        MTLArgumentBuffersTier(raw.argumentBuffersSupport)

    override fun supports32BitFloatFiltering(): Boolean = raw.supports32BitFloatFiltering

    override fun supports32BitMSAA(): Boolean = raw.supports32BitMSAA

    override fun supportsQueryTextureLOD(): Boolean = raw.supportsQueryTextureLOD

    override fun supportsBCTextureCompression(): Boolean = appleOsBcTextureCompressionSupported(raw)

    override fun supportsPullModelInterpolation(): Boolean = raw.supportsPullModelInterpolation

    override fun supportsShaderBarycentricCoordinates(): Boolean = raw.supportsShaderBarycentricCoordinates

    override fun currentAllocatedSize(): NSUInteger = raw.currentAllocatedSize

    override fun newCommandQueue(): MTLCommandQueue? =
        raw.newCommandQueue()?.let { AppleMTLCommandQueue(it, this) }

    override fun newCommandQueue(maxCommandBufferCount: NSUInteger): MTLCommandQueue? =
        raw.newCommandQueueWithMaxCommandBufferCount(maxCommandBufferCount)?.let { AppleMTLCommandQueue(it, this) }

    override fun newCommandQueue(descriptor: MTLCommandQueueDescriptor): MTLCommandQueue? {
        val nativeDesc = platform.Metal.MTLCommandQueueDescriptor()
        nativeDesc.maxCommandBufferCount = descriptor.maxCommandBufferCount
        return raw.newCommandQueueWithDescriptor(nativeDesc)?.let { AppleMTLCommandQueue(it, this) }
    }

    override fun newBufferWithLength(length: NSUInteger, options: MTLResourceOptions): MTLBuffer? =
        raw.newBufferWithLength(length, options.rawValue)?.let { AppleMTLBuffer(it, this) }

    override fun newTextureWithDescriptor(descriptor: MTLTextureDescriptor): MTLTexture? = null

    override fun newLibraryWithSource(
        source: NSString,
        options: MTLCompileOptions?,
    ): Result<MTLLibrary, NSError> =
        memScoped {
            val errVar = alloc<ObjCObjectVar<platform.Foundation.NSError?>>()
            val nativeOpts =
                options?.let { opts ->
                    platform.Metal.MTLCompileOptions().apply {
                        fastMathEnabled = opts.fastMathEnabled()
                    }
                }
            val lib = raw.newLibraryWithSource(source.rawString, nativeOpts, errVar.ptr)
            if (lib != null) {
                Result.Ok(AppleMTLLibrary(lib, this@AppleMTLDevice))
            } else {
                Result.Err(errVar.value.toObjc2Error(NSString("MTLLibraryErrorDomain")))
            }
        }

    override fun newComputePipelineStateWithFunction(
        function: MTLFunction,
    ): Result<MTLComputePipelineState, NSError> {
        val appleFn =
            function as? AppleMTLFunction
                ?: return Result.Err(NSError(domain = NSString("MTLLibraryErrorDomain"), code = 5L))
        return memScoped {
            val errVar = alloc<ObjCObjectVar<platform.Foundation.NSError?>>()
            val state = raw.newComputePipelineStateWithFunction(appleFn.raw, errVar.ptr)
            if (state != null) {
                Result.Ok(AppleMTLComputePipelineState(state, this@AppleMTLDevice))
            } else {
                Result.Err(errVar.value.toObjc2Error(NSString("MTLLibraryErrorDomain")))
            }
        }
    }

    override fun newBinaryArchiveWithDescriptor(
        descriptor: MTLBinaryArchiveDescriptor,
    ): Result<MTLBinaryArchive, NSError> =
        memScoped {
            val errVar = alloc<ObjCObjectVar<platform.Foundation.NSError?>>()
            val nativeDesc = platform.Metal.MTLBinaryArchiveDescriptor()
            val descUrl = descriptor.url()
            if (descUrl != null) {
                nativeDesc.url = platform.Foundation.NSURL.URLWithString(descUrl.stringRepresentation)
            }
            val archive = raw.newBinaryArchiveWithDescriptor(nativeDesc, errVar.ptr)
            if (archive != null) {
                Result.Ok(AppleMTLBinaryArchive(archive, this@AppleMTLDevice))
            } else {
                Result.Err(errVar.value.toObjc2Error(MTLBinaryArchiveDomain))
            }
        }
}

internal class AppleMTLBuffer(
    internal val raw: platform.Metal.MTLBufferProtocol,
    private val ownerDevice: AppleMTLDevice,
) : NSObject(),
    MTLBuffer {
    override fun allocatedSize(): NSUInteger = raw.allocatedSize

    override fun label(): NSString? = raw.label?.let(::NSString)

    override fun setLabel(label: NSString?) {
        raw.setLabel(label?.rawString)
    }

    override fun device(): MTLDevice = ownerDevice

    override fun cpuCacheMode(): MTLCPUCacheMode = MTLCPUCacheMode(raw.cpuCacheMode)

    override fun storageMode(): MTLStorageMode = MTLStorageMode(raw.storageMode)

    override fun hazardTrackingMode(): MTLHazardTrackingMode = MTLHazardTrackingMode(raw.hazardTrackingMode)

    override fun resourceOptions(): MTLResourceOptions = MTLResourceOptions(raw.resourceOptions)

    override fun setPurgeableState(state: MTLPurgeableState): MTLPurgeableState =
        MTLPurgeableState(raw.setPurgeableState(state.rawValue))

    override fun heap(): MTLHeap? = null

    override fun heapOffset(): NSUInteger = raw.heapOffset

    override fun makeAliasable() {
        raw.makeAliasable()
    }

    override fun isAliasable(): Boolean = raw.isAliasable()

    override fun length(): NSUInteger = raw.length

    override fun contents(): NonNull {
        val ptrAddr = raw.contents()?.rawValue?.toLong() ?: 1L
        return NonNull.newUnchecked(MutPtr(ptrAddr))
    }

    override fun didModifyRange(range: NSRange) {
        appleOsBufferDidModifyRange(raw, range.location, range.length)
    }

    override fun newTextureWithDescriptor(
        descriptor: MTLTextureDescriptor,
        offset: NSUInteger,
        bytesPerRow: NSUInteger,
    ): MTLTexture? = null

    override fun addDebugMarker(marker: NSString, range: NSRange) {
        raw.addDebugMarker(marker.rawString, NSMakeRange(range.location, range.length))
    }

    override fun removeAllDebugMarkers() {
        raw.removeAllDebugMarkers()
    }

    override fun remoteStorageBuffer(): MTLBuffer? = null

    override fun newRemoteBufferViewForDevice(device: MTLDevice): MTLBuffer? = null

    override fun gpuAddress(): ULong = raw.gpuAddress
}

internal class AppleMTLCommandQueue(
    internal val raw: platform.Metal.MTLCommandQueueProtocol,
    private val ownerDevice: AppleMTLDevice,
) : NSObject(),
    MTLCommandQueue {
    override fun label(): NSString? = raw.label?.let(::NSString)

    override fun setLabel(label: NSString?) {
        raw.setLabel(label?.rawString)
    }

    override fun device(): MTLDevice = ownerDevice

    override fun commandBuffer(): MTLCommandBuffer? =
        raw.commandBuffer()?.let { AppleMTLCommandBuffer(it, ownerDevice, this) }

    override fun commandBufferWithUnretainedReferences(): MTLCommandBuffer? =
        raw.commandBufferWithUnretainedReferences()?.let { AppleMTLCommandBuffer(it, ownerDevice, this) }

    override fun insertDebugCaptureBoundary() {
        raw.insertDebugCaptureBoundary()
    }
}

internal class AppleMTLCommandBuffer(
    internal val raw: platform.Metal.MTLCommandBufferProtocol,
    private val ownerDevice: AppleMTLDevice,
    private val ownerQueue: AppleMTLCommandQueue,
) : NSObject(),
    MTLCommandBuffer {
    override fun device(): MTLDevice = ownerDevice

    override fun commandQueue(): MTLCommandQueue = ownerQueue

    override fun retainedReferences(): Boolean = raw.retainedReferences

    override fun label(): NSString? = raw.label?.let(::NSString)

    override fun setLabel(label: NSString?) {
        raw.setLabel(label?.rawString)
    }

    override fun status(): MTLCommandBufferStatus = MTLCommandBufferStatus(raw.status)

    override fun enqueue() {
        raw.enqueue()
    }

    override fun commit() {
        raw.commit()
    }

    override fun addScheduledHandler(block: MTLCommandBufferHandler) {
        raw.addScheduledHandler {
            block(this)
        }
    }

    override fun waitUntilScheduled() {
        raw.waitUntilScheduled()
    }

    override fun addCompletedHandler(block: MTLCommandBufferHandler) {
        raw.addCompletedHandler {
            block(this)
        }
    }

    override fun waitUntilCompleted() {
        raw.waitUntilCompleted()
    }

    override fun renderCommandEncoderWithDescriptor(
        renderPassDescriptor: MTLRenderPassDescriptor,
    ): MTLRenderCommandEncoder? = null

    override fun computeCommandEncoder(): MTLComputeCommandEncoder? =
        raw.computeCommandEncoder()?.let { AppleMTLComputeCommandEncoder(it, ownerDevice) }

    override fun blitCommandEncoder(): MTLBlitCommandEncoder? =
        raw.blitCommandEncoder()?.let { AppleMTLBlitCommandEncoder(it, ownerDevice) }
}

internal class AppleMTLComputeCommandEncoder(
    internal val raw: platform.Metal.MTLComputeCommandEncoderProtocol,
    private val ownerDevice: AppleMTLDevice,
) : NSObject(),
    MTLComputeCommandEncoder {
    override fun device(): MTLDevice = ownerDevice

    override fun label(): NSString? = raw.label?.let(::NSString)

    override fun setLabel(label: NSString?) {
        raw.setLabel(label?.rawString)
    }

    override fun endEncoding() {
        raw.endEncoding()
    }

    override fun insertDebugSignpost(string: NSString) {
        raw.insertDebugSignpost(string.rawString)
    }

    override fun pushDebugGroup(string: NSString) {
        raw.pushDebugGroup(string.rawString)
    }

    override fun popDebugGroup() {
        raw.popDebugGroup()
    }

    override fun dispatchType(): MTLDispatchType = MTLDispatchType(raw.dispatchType.value)

    override fun setComputePipelineState(state: MTLComputePipelineState) {
        val appleState = state as? AppleMTLComputePipelineState ?: return
        raw.setComputePipelineState(appleState.raw)
    }

    override fun setBuffer(buffer: MTLBuffer?, offset: NSUInteger, index: NSUInteger) {
        val appleBuf = buffer as? AppleMTLBuffer
        raw.setBuffer(appleBuf?.raw, offset, index)
    }

    override fun setBufferOffset(offset: NSUInteger, index: NSUInteger) {
        raw.setBufferOffset(offset, index)
    }

    override fun setTexture(texture: MTLTexture?, index: NSUInteger) {
        if (texture == null) {
            raw.setTexture(null, index)
        }
    }

    override fun setSamplerState(sampler: Any?, index: NSUInteger) {
        if (sampler == null) {
            raw.setSamplerState(null, index)
        }
    }

    override fun setThreadgroupMemoryLength(length: NSUInteger, atIndex: NSUInteger) {
        raw.setThreadgroupMemoryLength(length, atIndex)
    }

    override fun dispatchThreadgroups(threadgroupsPerGrid: MTLSize, threadsPerThreadgroup: MTLSize) {
        raw.dispatchThreadgroups(
            platform.Metal.MTLSizeMake(threadgroupsPerGrid.width, threadgroupsPerGrid.height, threadgroupsPerGrid.depth),
            platform.Metal.MTLSizeMake(threadsPerThreadgroup.width, threadsPerThreadgroup.height, threadsPerThreadgroup.depth),
        )
    }

    override fun dispatchThreadgroupsWithIndirectBuffer(
        indirectBuffer: MTLBuffer,
        indirectBufferOffset: NSUInteger,
        threadsPerThreadgroup: MTLSize,
    ) {
        val appleBuf = indirectBuffer as? AppleMTLBuffer ?: return
        raw.dispatchThreadgroupsWithIndirectBuffer(
            appleBuf.raw,
            indirectBufferOffset,
            platform.Metal.MTLSizeMake(threadsPerThreadgroup.width, threadsPerThreadgroup.height, threadsPerThreadgroup.depth),
        )
    }

    override fun dispatchThreads(threadsPerGrid: MTLSize, threadsPerThreadgroup: MTLSize) {
        raw.dispatchThreads(
            platform.Metal.MTLSizeMake(threadsPerGrid.width, threadsPerGrid.height, threadsPerGrid.depth),
            platform.Metal.MTLSizeMake(threadsPerThreadgroup.width, threadsPerThreadgroup.height, threadsPerThreadgroup.depth),
        )
    }

    override fun updateFence(fence: Any) {
        fence.hashCode()
    }

    override fun waitForFence(fence: Any) {
        fence.hashCode()
    }

    override fun useResource(resource: MTLResource, usage: MTLResourceUsage) {
        val appleBuf = resource as? AppleMTLBuffer ?: return
        raw.useResource(appleBuf.raw, usage.rawValue)
    }

    override fun useHeap(heap: MTLHeap) {
        heap.hash()
    }

    override fun memoryBarrier(scope: Any) {
        scope.hashCode()
    }
}

internal class AppleMTLBlitCommandEncoder(
    internal val raw: platform.Metal.MTLBlitCommandEncoderProtocol,
    private val ownerDevice: AppleMTLDevice,
) : NSObject(),
    MTLBlitCommandEncoder {
    override fun device(): MTLDevice = ownerDevice

    override fun label(): NSString? = raw.label?.let(::NSString)

    override fun setLabel(label: NSString?) {
        raw.setLabel(label?.rawString)
    }

    override fun endEncoding() {
        raw.endEncoding()
    }

    override fun insertDebugSignpost(string: NSString) {
        raw.insertDebugSignpost(string.rawString)
    }

    override fun pushDebugGroup(string: NSString) {
        raw.pushDebugGroup(string.rawString)
    }

    override fun popDebugGroup() {
        raw.popDebugGroup()
    }

    override fun synchronizeResource(resource: MTLResource) {
        resource.hash()
    }

    override fun synchronizeTexture(texture: MTLTexture, slice: NSUInteger, level: NSUInteger) {
        texture.hash()
        slice.hashCode()
        level.hashCode()
    }

    override fun copyFromTexture(
        sourceTexture: MTLTexture,
        sourceSlice: NSUInteger,
        sourceLevel: NSUInteger,
        sourceOrigin: MTLOrigin,
        sourceSize: MTLSize,
        destinationTexture: MTLTexture,
        destinationSlice: NSUInteger,
        destinationLevel: NSUInteger,
        destinationOrigin: MTLOrigin,
    ) {
        sourceTexture.hash()
        sourceSlice.hashCode()
        sourceLevel.hashCode()
        sourceOrigin.hashCode()
        sourceSize.hashCode()
        destinationTexture.hash()
        destinationSlice.hashCode()
        destinationLevel.hashCode()
        destinationOrigin.hashCode()
    }

    override fun copyFromBuffer(
        sourceBuffer: MTLBuffer,
        sourceOffset: NSUInteger,
        sourceBytesPerRow: NSUInteger,
        sourceBytesPerImage: NSUInteger,
        sourceSize: MTLSize,
        destinationTexture: MTLTexture,
        destinationSlice: NSUInteger,
        destinationLevel: NSUInteger,
        destinationOrigin: MTLOrigin,
    ) {
        sourceBuffer.hash()
        sourceOffset.hashCode()
        sourceBytesPerRow.hashCode()
        sourceBytesPerImage.hashCode()
        sourceSize.hashCode()
        destinationTexture.hash()
        destinationSlice.hashCode()
        destinationLevel.hashCode()
        destinationOrigin.hashCode()
    }

    override fun copyFromBuffer(
        sourceBuffer: MTLBuffer,
        sourceOffset: NSUInteger,
        sourceBytesPerRow: NSUInteger,
        sourceBytesPerImage: NSUInteger,
        sourceSize: MTLSize,
        destinationTexture: MTLTexture,
        destinationSlice: NSUInteger,
        destinationLevel: NSUInteger,
        destinationOrigin: MTLOrigin,
        options: MTLBlitOption,
    ) {
        sourceBuffer.hash()
        sourceOffset.hashCode()
        sourceBytesPerRow.hashCode()
        sourceBytesPerImage.hashCode()
        sourceSize.hashCode()
        destinationTexture.hash()
        destinationSlice.hashCode()
        destinationLevel.hashCode()
        destinationOrigin.hashCode()
        options.hashCode()
    }

    override fun copyFromTexture(
        sourceTexture: MTLTexture,
        sourceSlice: NSUInteger,
        sourceLevel: NSUInteger,
        sourceOrigin: MTLOrigin,
        sourceSize: MTLSize,
        destinationBuffer: MTLBuffer,
        destinationOffset: NSUInteger,
        destinationBytesPerRow: NSUInteger,
        destinationBytesPerImage: NSUInteger,
    ) {
        sourceTexture.hash()
        sourceSlice.hashCode()
        sourceLevel.hashCode()
        sourceOrigin.hashCode()
        sourceSize.hashCode()
        destinationBuffer.hash()
        destinationOffset.hashCode()
        destinationBytesPerRow.hashCode()
        destinationBytesPerImage.hashCode()
    }

    override fun copyFromTexture(
        sourceTexture: MTLTexture,
        sourceSlice: NSUInteger,
        sourceLevel: NSUInteger,
        sourceOrigin: MTLOrigin,
        sourceSize: MTLSize,
        destinationBuffer: MTLBuffer,
        destinationOffset: NSUInteger,
        destinationBytesPerRow: NSUInteger,
        destinationBytesPerImage: NSUInteger,
        options: MTLBlitOption,
    ) {
        sourceTexture.hash()
        sourceSlice.hashCode()
        sourceLevel.hashCode()
        sourceOrigin.hashCode()
        sourceSize.hashCode()
        destinationBuffer.hash()
        destinationOffset.hashCode()
        destinationBytesPerRow.hashCode()
        destinationBytesPerImage.hashCode()
        options.hashCode()
    }

    override fun generateMipmapsForTexture(texture: MTLTexture) {
        texture.hash()
    }

    override fun fillBuffer(buffer: MTLBuffer, range: NSRange, value: UByte) {
        val appleBuf = buffer as? AppleMTLBuffer ?: return
        raw.fillBuffer(appleBuf.raw, NSMakeRange(range.location, range.length), value)
    }

    override fun copyFromTexture(
        sourceTexture: MTLTexture,
        sourceSlice: NSUInteger,
        sourceLevel: NSUInteger,
        toTexture: MTLTexture,
        destinationSlice: NSUInteger,
        destinationLevel: NSUInteger,
        sliceCount: NSUInteger,
        levelCount: NSUInteger,
    ) {
        sourceTexture.hash()
        sourceSlice.hashCode()
        sourceLevel.hashCode()
        toTexture.hash()
        destinationSlice.hashCode()
        destinationLevel.hashCode()
        sliceCount.hashCode()
        levelCount.hashCode()
    }

    override fun copyFromTexture(sourceTexture: MTLTexture, toTexture: MTLTexture) {
        sourceTexture.hash()
        toTexture.hash()
    }

    override fun copyFromBuffer(
        sourceBuffer: MTLBuffer,
        sourceOffset: NSUInteger,
        destinationBuffer: MTLBuffer,
        destinationOffset: NSUInteger,
        size: NSUInteger,
    ) {
        val src = sourceBuffer as? AppleMTLBuffer ?: return
        val dst = destinationBuffer as? AppleMTLBuffer ?: return
        raw.copyFromBuffer(src.raw, sourceOffset, dst.raw, destinationOffset, size)
    }

    override fun updateFence(fence: Any) {
        fence.hashCode()
    }

    override fun waitForFence(fence: Any) {
        fence.hashCode()
    }

    override fun getTextureAccessCounters(
        texture: MTLTexture,
        region: MTLRegion,
        mipLevel: NSUInteger,
        slice: NSUInteger,
        resetCounters: Boolean,
        countersBuffer: MTLBuffer,
        countersBufferOffset: NSUInteger,
    ) {
        texture.hash()
        region.hashCode()
        mipLevel.hashCode()
        slice.hashCode()
        resetCounters.hashCode()
        countersBuffer.hash()
        countersBufferOffset.hashCode()
    }

    override fun resetTextureAccessCounters(
        texture: MTLTexture,
        region: MTLRegion,
        mipLevel: NSUInteger,
        slice: NSUInteger,
    ) {
        texture.hash()
        region.hashCode()
        mipLevel.hashCode()
        slice.hashCode()
    }

    override fun optimizeContentsForGPUAccess(texture: MTLTexture) {
        texture.hash()
    }

    override fun optimizeContentsForGPUAccess(texture: MTLTexture, slice: NSUInteger, level: NSUInteger) {
        texture.hash()
        slice.hashCode()
        level.hashCode()
    }

    override fun optimizeContentsForCPUAccess(texture: MTLTexture) {
        texture.hash()
    }

    override fun optimizeContentsForCPUAccess(texture: MTLTexture, slice: NSUInteger, level: NSUInteger) {
        texture.hash()
        slice.hashCode()
        level.hashCode()
    }

    override fun resetCommandsInBuffer(buffer: Any, range: NSRange) {
        buffer.hashCode()
        range.hashCode()
    }

    override fun copyIndirectCommandBuffer(
        source: Any,
        sourceRange: NSRange,
        destination: Any,
        destinationIndex: NSUInteger,
    ) {
        source.hashCode()
        sourceRange.hashCode()
        destination.hashCode()
        destinationIndex.hashCode()
    }

    override fun optimizeIndirectCommandBuffer(indirectCommandBuffer: Any, range: NSRange) {
        indirectCommandBuffer.hashCode()
        range.hashCode()
    }

    override fun sampleCountersInBuffer(sampleBuffer: Any, sampleIndex: NSUInteger, barrier: Boolean) {
        sampleBuffer.hashCode()
        sampleIndex.hashCode()
        barrier.hashCode()
    }

    override fun resolveCounters(
        sampleBuffer: Any,
        range: NSRange,
        destinationBuffer: MTLBuffer,
        destinationOffset: NSUInteger,
    ) {
        sampleBuffer.hashCode()
        range.hashCode()
        destinationBuffer.hash()
        destinationOffset.hashCode()
    }
}

internal class AppleMTLLibrary(
    internal val raw: platform.Metal.MTLLibraryProtocol,
    private val ownerDevice: AppleMTLDevice,
) : NSObject(),
    MTLLibrary {
    override fun label(): NSString? = raw.label?.let(::NSString)

    override fun setLabel(label: NSString?) {
        raw.setLabel(label?.rawString)
    }

    override fun device(): MTLDevice = ownerDevice

    override fun newFunctionWithName(functionName: NSString): MTLFunction? =
        raw.newFunctionWithName(functionName.rawString)?.let { AppleMTLFunction(it, ownerDevice) }

    override fun newFunctionWithName(name: NSString, constantValues: MTLFunctionConstantValues): MTLFunction? {
        constantValues.hash()
        return newFunctionWithName(name)
    }

    override fun functionNames(): NSArray<NSString> {
        val names = raw.functionNames.mapNotNull { (it as? String)?.let(::NSString) }
        return NSArray.fromSlice(names)
    }

    override fun type(): MTLLibraryType = MTLLibraryType(raw.type)

    override fun installName(): NSString? = raw.installName?.let(::NSString)
}

internal class AppleMTLFunction(
    internal val raw: platform.Metal.MTLFunctionProtocol,
    private val ownerDevice: AppleMTLDevice,
) : NSObject(),
    MTLFunction {
    override fun label(): NSString? = raw.label?.let(::NSString)

    override fun setLabel(label: NSString?) {
        raw.setLabel(label?.rawString)
    }

    override fun device(): MTLDevice = ownerDevice

    override fun functionType(): MTLFunctionType = MTLFunctionType(raw.functionType)

    override fun patchType(): MTLPatchType = MTLPatchType(raw.patchType)

    override fun patchControlPointCount(): NSInteger = raw.patchControlPointCount

    override fun vertexAttributes(): NSArray<MTLVertexAttribute>? = null

    override fun stageInputAttributes(): NSArray<MTLVertexAttribute>? = null

    override fun name(): NSString = NSString(raw.name)

    override fun functionConstantsDictionary(): NSDictionary<NSString, MTLFunctionConstant> = NSDictionary()
}

internal class AppleMTLComputePipelineState(
    internal val raw: platform.Metal.MTLComputePipelineStateProtocol,
    private val ownerDevice: AppleMTLDevice,
) : NSObject(),
    MTLComputePipelineState {
    override fun label(): NSString? = raw.label?.let(::NSString)

    override fun device(): MTLDevice = ownerDevice

    override fun maxTotalThreadsPerThreadgroup(): NSUInteger = raw.maxTotalThreadsPerThreadgroup

    override fun threadExecutionWidth(): NSUInteger = raw.threadExecutionWidth

    override fun staticThreadgroupMemoryLength(): NSUInteger = raw.staticThreadgroupMemoryLength

    override fun supportIndirectCommandBuffers(): Boolean = raw.supportIndirectCommandBuffers
}

internal class AppleMTLBinaryArchive(
    internal val raw: platform.Metal.MTLBinaryArchiveProtocol,
    private val ownerDevice: AppleMTLDevice,
) : NSObject(),
    MTLBinaryArchive {
    override fun label(): NSString? = raw.label?.let(::NSString)

    override fun setLabel(label: NSString?) {
        raw.setLabel(label?.rawString)
    }

    override fun device(): MTLDevice = ownerDevice

    override fun serializeToURL(url: NSURL): Result<Unit, NSError> {
        val nativeUrl =
            platform.Foundation.NSURL.URLWithString(url.stringRepresentation)
                ?: return Result.Err(NSError(domain = MTLBinaryArchiveDomain, code = 1L))
        return memScoped {
            val errVar = alloc<ObjCObjectVar<platform.Foundation.NSError?>>()
            val ok = raw.serializeToURL(nativeUrl, errVar.ptr)
            if (ok) {
                Result.Ok(Unit)
            } else {
                Result.Err(errVar.value.toObjc2Error(MTLBinaryArchiveDomain))
            }
        }
    }
}
