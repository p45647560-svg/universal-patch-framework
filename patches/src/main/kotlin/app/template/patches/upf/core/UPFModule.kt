
package app.template.patches.upf.core

/**
 * Universal Patch Framework
 * Core module definition.
 */
data class UPFModule(
    val id: String,
    val name: String,
    val version: String,
    val description: String
) {
    init {
        require(id.matches(Regex("[a-z0-9._-]+"))) {
            "Invalid module ID: $id"
        }

        require(name.isNotBlank()) {
            "Module name cannot be empty"
        }

        require(version.isNotBlank()) {
            "Module version cannot be empty"
        }
    }
}
