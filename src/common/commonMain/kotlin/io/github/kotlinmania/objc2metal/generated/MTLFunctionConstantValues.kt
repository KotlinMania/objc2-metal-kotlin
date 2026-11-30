// port-lint: source generated/MTLFunctionConstantValues.rs
package io.github.kotlinmania.objc2metal.generated

import io.github.kotlinmania.objc2foundation.NSObject
import io.github.kotlinmania.objc2foundation.NSRange
import io.github.kotlinmania.objc2foundation.NSString
import io.github.kotlinmania.objc2foundation.NSUInteger

open class MTLFunctionConstantValues : NSObject() {
    typealias Result = MTLFunctionConstantValues

    private data class ConstantEntry(
        val value: Any,
        val type: MTLDataType,
    )

    private val indexedValues: MutableMap<NSUInteger, ConstantEntry> = mutableMapOf()
    private val rangedValues: MutableMap<NSRange, ConstantEntry> = mutableMapOf()
    private val namedValues: MutableMap<NSString, ConstantEntry> = mutableMapOf()

    open fun setConstantValue(value: Any, type: MTLDataType, atIndex: NSUInteger) {
        indexedValues[atIndex] = ConstantEntry(value, type)
    }

    open fun setConstantValues(values: Any, type: MTLDataType, withRange: NSRange) {
        rangedValues[withRange] = ConstantEntry(values, type)
    }

    open fun setConstantValue(value: Any, type: MTLDataType, withName: NSString) {
        namedValues[withName] = ConstantEntry(value, type)
    }

    open fun reset() {
        indexedValues.clear()
        rangedValues.clear()
        namedValues.clear()
    }

    companion object {
        fun defaultRetained(): MTLFunctionConstantValues = MTLFunctionConstantValues()
    }
}
