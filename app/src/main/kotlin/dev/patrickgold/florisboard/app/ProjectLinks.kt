/*
 * Copyright (C) 2027 The BranchBoard Contributors
 * SPDX-License-Identifier: Apache-2.0
 */

package dev.patrickgold.florisboard.app

import dev.patrickgold.florisboard.BuildConfig

internal object ProjectLinks {
    const val REPOSITORY = "https://github.com/saksonovdev/branchboard-ime"
    const val ISSUES = "$REPOSITORY/issues"

    // Source archives have no Git metadata. Development builds may have no release tag.
    private val revision = BuildConfig.BUILD_COMMIT_HASH.takeUnless { it == "null" } ?: "main"
    val source = "$REPOSITORY/tree/$revision"
    val privacy = "$REPOSITORY/blob/$revision/PRIVACY.md"
    val changes = "$REPOSITORY/commits/$revision"
}
