package app.template.patches.upf.core

/**
 * Universal Patch Framework
 * Fingerprint specification.
 */
data class UPFFingerprintSpec(
    val id: String,
    val definingClass: String? = null,
    val methodName: String? = null,
    val returnType: String? = null,
    val parameters: List<String> = emptyList(),
    val requiredStrings: List<String> = emptyList()
) {
    init {
        require(id.isNotBlank()) {
            "Fingerprint ID cannot be empty"
        }

        require(
            definingClass != null ||
            methodName != null ||
            returnType != null ||
            parameters.isNotEmpty() ||
            requiredStrings.isNotEmpty()
        ) {
            "Fingerprint must contain at least one criterion"
        }
    }
}
