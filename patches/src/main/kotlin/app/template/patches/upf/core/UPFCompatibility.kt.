package app.template.patches.upf.core

/**
 * Universal Patch Framework
 * Application compatibility manager.
 */
data class UPFCompatibility(
    val packageName: String,
    val minVersionCode: Long,
    val maxVersionCode: Long
) {

    init {
        require(packageName.isNotBlank()) {
            "Package name cannot be empty"
        }

        require(minVersionCode >= 0) {
            "Minimum version code cannot be negative"
        }

        require(maxVersionCode >= minVersionCode) {
            "Invalid version range"
        }
    }

    fun matches(
        targetPackage: String,
        targetVersionCode: Long
    ): Boolean {
        return packageName == targetPackage &&
            targetVersionCode in minVersionCode..maxVersionCode
    }
}
