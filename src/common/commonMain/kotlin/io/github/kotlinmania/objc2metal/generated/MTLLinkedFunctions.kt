// port-lint: source generated/MTLLinkedFunctions.rs
package io.github.kotlinmania.objc2metal.generated

import io.github.kotlinmania.objc2foundation.NSArray
import io.github.kotlinmania.objc2foundation.NSCopying
import io.github.kotlinmania.objc2foundation.NSDictionary
import io.github.kotlinmania.objc2foundation.NSObject
import io.github.kotlinmania.objc2foundation.NSObjectProtocol
import io.github.kotlinmania.objc2foundation.NSString

/**
 * A class to set functions to be linked.
 */
open class MTLLinkedFunctions :
    NSObject(),
    NSCopying,
    NSObjectProtocol {
    typealias Result = MTLLinkedFunctions

    private var _functionsBacking: NSArray<MTLFunction>? = null

    open fun functions(): NSArray<MTLFunction>? = _functionsBacking

    open fun setFunctions(functions: NSArray<MTLFunction>?) {
        _functionsBacking = functions
    }

    private var _binaryFunctionsBacking: NSArray<MTLFunction>? = null

    open fun binaryFunctions(): NSArray<MTLFunction>? = _binaryFunctionsBacking

    open fun setBinaryFunctions(binary_functions: NSArray<MTLFunction>?) {
        _binaryFunctionsBacking = binary_functions
    }

    private var _groupsBacking: NSDictionary<NSString, NSArray<MTLFunction>>? = null

    open fun groups(): NSDictionary<NSString, NSArray<MTLFunction>>? = _groupsBacking

    open fun setGroups(groups: NSDictionary<NSString, NSArray<MTLFunction>>?) {
        _groupsBacking = groups
    }

    private var _privateFunctionsBacking: NSArray<MTLFunction>? = null

    open fun privateFunctions(): NSArray<MTLFunction>? = _privateFunctionsBacking

    open fun setPrivateFunctions(private_functions: NSArray<MTLFunction>?) {
        _privateFunctionsBacking = private_functions
    }

    override fun copy(): Any = this

    companion object {
        fun linkedFunctions(): MTLLinkedFunctions = MTLLinkedFunctions()

        fun init(): MTLLinkedFunctions = MTLLinkedFunctions()

        fun new(): MTLLinkedFunctions = MTLLinkedFunctions()

        fun default_retained(): MTLLinkedFunctions = new()
    }
}
