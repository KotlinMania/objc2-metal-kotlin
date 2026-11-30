// port-lint: source generated/MTLFunctionStitching.rs
package io.github.kotlinmania.objc2metal.generated

import io.github.kotlinmania.objc2foundation.NSArray
import io.github.kotlinmania.objc2foundation.NSCopying
import io.github.kotlinmania.objc2foundation.NSObject
import io.github.kotlinmania.objc2foundation.NSObjectProtocol
import io.github.kotlinmania.objc2foundation.NSString
import io.github.kotlinmania.objc2foundation.NSUInteger

/**
 * Options for creating a stitched library.
 */
data class MTLStitchedLibraryOptions(
    val rawValue: NSUInteger = 0uL,
) {
    companion object {
        val None = MTLStitchedLibraryOptions(0uL)
        val FailOnBinaryArchiveMiss = MTLStitchedLibraryOptions(1uL shl 0)
        val StoreLibraryInMetalPipelinesScript = MTLStitchedLibraryOptions(1uL shl 1)

        const val ENCODING: String = "Q"
        const val ENCODING_REF: String = "^Q"
    }
}

/**
 * An attribute to be applied to the produced stitched function.
 */
interface MTLFunctionStitchingAttribute : NSObjectProtocol

/**
 * Applies always_inline attribute to the stitched function.
 */
open class MTLFunctionStitchingAttributeAlwaysInline :
    NSObject(),
    MTLFunctionStitchingAttribute {
    companion object {
        fun init(): MTLFunctionStitchingAttributeAlwaysInline = MTLFunctionStitchingAttributeAlwaysInline()

        fun new(): MTLFunctionStitchingAttributeAlwaysInline = MTLFunctionStitchingAttributeAlwaysInline()
    }
}

/**
 * A node used in a graph for stitching.
 */
interface MTLFunctionStitchingNode :
    NSObjectProtocol,
    NSCopying

/**
 * An indexed input node of the produced stitched function.
 */
open class MTLFunctionStitchingInputNode :
    NSObject(),
    MTLFunctionStitchingNode {
    typealias Result = MTLFunctionStitchingInputNode

    private var _argumentIndexBacking: NSUInteger = 0uL

    open fun argumentIndex(): NSUInteger = _argumentIndexBacking

    open fun setArgumentIndex(argument_index: NSUInteger) {
        _argumentIndexBacking = argument_index
    }

    override fun copy(): Any = this

    companion object {
        fun initWithArgumentIndex(argument: NSUInteger): MTLFunctionStitchingInputNode = MTLFunctionStitchingInputNode()

        fun init(): MTLFunctionStitchingInputNode = MTLFunctionStitchingInputNode()

        fun new(): MTLFunctionStitchingInputNode = MTLFunctionStitchingInputNode()
    }
}

/**
 * A function node that calls the specified function.
 */
open class MTLFunctionStitchingFunctionNode :
    NSObject(),
    MTLFunctionStitchingNode {
    typealias Result = MTLFunctionStitchingFunctionNode

    private var _nameBacking: NSString = NSString("")

    open fun name(): NSString = _nameBacking

    open fun setName(name: NSString) {
        _nameBacking = name
    }

    private var _argumentsBacking: NSArray<MTLFunctionStitchingNode> = NSArray()

    open fun arguments(): NSArray<MTLFunctionStitchingNode> = _argumentsBacking

    open fun setArguments(arguments: NSArray<MTLFunctionStitchingNode>) {
        _argumentsBacking = arguments
    }

    private var _controlDependenciesBacking: NSArray<MTLFunctionStitchingFunctionNode> = NSArray()

    open fun controlDependencies(): NSArray<MTLFunctionStitchingFunctionNode> = _controlDependenciesBacking

    open fun setControlDependencies(control_dependencies: NSArray<MTLFunctionStitchingFunctionNode>) {
        _controlDependenciesBacking = control_dependencies
    }

    override fun copy(): Any = this

    companion object {
        fun initWithName_arguments_controlDependencies(
            name: NSString,
            arguments: NSArray<MTLFunctionStitchingNode>,
            control_dependencies: NSArray<MTLFunctionStitchingFunctionNode>,
        ): MTLFunctionStitchingFunctionNode = MTLFunctionStitchingFunctionNode()

        fun init(): MTLFunctionStitchingFunctionNode = MTLFunctionStitchingFunctionNode()

        fun new(): MTLFunctionStitchingFunctionNode = MTLFunctionStitchingFunctionNode()
    }
}

/**
 * A function graph that describes a directed acyclic graph.
 */
open class MTLFunctionStitchingGraph :
    NSObject(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLFunctionStitchingGraph

    private var _functionNameBacking: NSString = NSString("")

    open fun functionName(): NSString = _functionNameBacking

    open fun setFunctionName(function_name: NSString) {
        _functionNameBacking = function_name
    }

    private var _nodesBacking: NSArray<MTLFunctionStitchingFunctionNode> = NSArray()

    open fun nodes(): NSArray<MTLFunctionStitchingFunctionNode> = _nodesBacking

    open fun setNodes(nodes: NSArray<MTLFunctionStitchingFunctionNode>) {
        _nodesBacking = nodes
    }

    private var _outputNodeBacking: MTLFunctionStitchingFunctionNode? = null

    open fun outputNode(): MTLFunctionStitchingFunctionNode? = _outputNodeBacking

    open fun setOutputNode(output_node: MTLFunctionStitchingFunctionNode?) {
        _outputNodeBacking = output_node
    }

    private var _attributesBacking: NSArray<MTLFunctionStitchingAttribute> = NSArray()

    open fun attributes(): NSArray<MTLFunctionStitchingAttribute> = _attributesBacking

    open fun setAttributes(attributes: NSArray<MTLFunctionStitchingAttribute>) {
        _attributesBacking = attributes
    }

    override fun copy(): Any = this

    companion object {
        fun initWithFunctionName_nodes_outputNode_attributes(
            function_name: NSString,
            nodes: NSArray<MTLFunctionStitchingFunctionNode>,
            output_node: MTLFunctionStitchingFunctionNode?,
            attributes: NSArray<MTLFunctionStitchingAttribute>,
        ): MTLFunctionStitchingGraph = MTLFunctionStitchingGraph()

        fun init(): MTLFunctionStitchingGraph = MTLFunctionStitchingGraph()

        fun new(): MTLFunctionStitchingGraph = MTLFunctionStitchingGraph()
    }
}

/**
 * Descriptor for creating a stitched library.
 */
open class MTLStitchedLibraryDescriptor :
    NSObject(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLStitchedLibraryDescriptor

    private var _functionGraphsBacking: NSArray<MTLFunctionStitchingGraph> = NSArray()

    open fun functionGraphs(): NSArray<MTLFunctionStitchingGraph> = _functionGraphsBacking

    open fun setFunctionGraphs(function_graphs: NSArray<MTLFunctionStitchingGraph>) {
        _functionGraphsBacking = function_graphs
    }

    private var _functionsBacking: NSArray<MTLFunction> = NSArray()

    open fun functions(): NSArray<MTLFunction> = _functionsBacking

    open fun setFunctions(functions: NSArray<MTLFunction>) {
        _functionsBacking = functions
    }

    private var _binaryArchivesBacking: NSArray<MTLBinaryArchive> = NSArray()

    open fun binaryArchives(): NSArray<MTLBinaryArchive> = _binaryArchivesBacking

    open fun setBinaryArchives(binary_archives: NSArray<MTLBinaryArchive>) {
        _binaryArchivesBacking = binary_archives
    }

    private var _optionsBacking: MTLStitchedLibraryOptions = MTLStitchedLibraryOptions.None

    open fun options(): MTLStitchedLibraryOptions = _optionsBacking

    open fun setOptions(options: MTLStitchedLibraryOptions) {
        _optionsBacking = options
    }

    override fun copy(): Any = this

    companion object {
        fun init(): MTLStitchedLibraryDescriptor = MTLStitchedLibraryDescriptor()

        fun new(): MTLStitchedLibraryDescriptor = MTLStitchedLibraryDescriptor()
    }
}
