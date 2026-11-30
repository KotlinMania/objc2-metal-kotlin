// port-lint: source generated/MTLFunctionDescriptor.rs
package io.github.kotlinmania.objc2metal.generated

import io.github.kotlinmania.objc2foundation.NSArray
import io.github.kotlinmania.objc2foundation.NSCopying
import io.github.kotlinmania.objc2foundation.NSObject
import io.github.kotlinmania.objc2foundation.NSObjectProtocol
import io.github.kotlinmania.objc2foundation.NSString
import io.github.kotlinmania.objc2foundation.NSUInteger

/**
 * Options for MTLFunction.
 */
data class MTLFunctionOptions(
    val rawValue: NSUInteger = 0uL,
) {
    companion object {
        val None = MTLFunctionOptions(0uL)
        val CompileToBinary = MTLFunctionOptions(1uL shl 0)
        val StoreFunctionInMetalPipelinesScript = MTLFunctionOptions(1uL shl 1)
        val StoreFunctionInMetalScript = MTLFunctionOptions(1uL shl 1)
        val FailOnBinaryArchiveMiss = MTLFunctionOptions(1uL shl 2)

        const val ENCODING: String = "Q"
        const val ENCODING_REF: String = "^Q"
    }
}

/**
 * Descriptor for creating an MTLFunction.
 */
open class MTLFunctionDescriptor :
    NSObject(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLFunctionDescriptor

    private var _nameBacking: NSString? = null

    open fun name(): NSString? = _nameBacking

    open fun setName(name: NSString?) {
        _nameBacking = name
    }

    private var _specializedNameBacking: NSString? = null

    open fun specializedName(): NSString? = _specializedNameBacking

    open fun setSpecializedName(specialized_name: NSString?) {
        _specializedNameBacking = specialized_name
    }

    private var _constantValuesBacking: MTLFunctionConstantValues? = null

    open fun constantValues(): MTLFunctionConstantValues? = _constantValuesBacking

    open fun setConstantValues(constant_values: MTLFunctionConstantValues?) {
        _constantValuesBacking = constant_values
    }

    private var _optionsBacking: MTLFunctionOptions = MTLFunctionOptions.None

    open fun options(): MTLFunctionOptions = _optionsBacking

    open fun setOptions(options: MTLFunctionOptions) {
        _optionsBacking = options
    }

    private var _binaryArchivesBacking: NSArray<MTLBinaryArchive>? = null

    open fun binaryArchives(): NSArray<MTLBinaryArchive>? = _binaryArchivesBacking

    open fun setBinaryArchives(binary_archives: NSArray<MTLBinaryArchive>?) {
        _binaryArchivesBacking = binary_archives
    }

    override fun copy(): Any = this

    companion object {
        fun functionDescriptor(): MTLFunctionDescriptor = MTLFunctionDescriptor()

        fun init(): MTLFunctionDescriptor = MTLFunctionDescriptor()

        fun new(): MTLFunctionDescriptor = MTLFunctionDescriptor()

        fun default_retained(): MTLFunctionDescriptor = new()
    }
}

/**
 * Descriptor for creating an intersection function.
 */
open class MTLIntersectionFunctionDescriptor : MTLFunctionDescriptor() {
    typealias Result = MTLIntersectionFunctionDescriptor

    companion object {
        fun init(): MTLIntersectionFunctionDescriptor = MTLIntersectionFunctionDescriptor()

        fun new(): MTLIntersectionFunctionDescriptor = MTLIntersectionFunctionDescriptor()
    }
}
