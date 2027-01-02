/*
 * Copyright (C) 2025 The FlorisBoard Contributors
 * Modified for BranchBoard in 2027.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package dev.patrickgold.florisboard

import android.content.ComponentName
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import dev.patrickgold.florisboard.app.FlorisAppActivity
import dev.patrickgold.florisboard.app.isBranchBoardLink
import dev.patrickgold.florisboard.lib.util.InputMethodUtils
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class BranchBoardIdentityTest {
    private val context = InstrumentationRegistry.getInstrumentation().targetContext

    @Test
    fun installHasItsOwnNameAndProviders() {
        assertEquals(BuildConfig.APPLICATION_ID, context.packageName)
        val expectedAppName = when (BuildConfig.APPLICATION_ID) {
            "io.github.saksonovdev.branchboard.debug" -> "BranchBoard Debug"
            "io.github.saksonovdev.branchboard.beta" -> "BranchBoard Beta"
            else -> "BranchBoard"
        }
        assertEquals(expectedAppName, context.applicationInfo.loadLabel(context.packageManager).toString())
        for (type in listOf("file", "clipboard")) {
            val authority = "${context.packageName}.provider.$type"
            val provider = context.packageManager.resolveContentProvider(authority, 0)
            assertEquals(context.packageName, provider?.packageName)
        }
    }

    @Test
    fun imeSelectionDistinguishesTheSameServiceClassInAnotherPackage() {
        val own = ComponentName(context, FlorisImeService::class.java).flattenToString()
        val original = ComponentName("dev.patrickgold.florisboard.debug", FlorisImeService::class.java.name)
            .flattenToString()
        assertTrue(InputMethodUtils.parseIsFlorisboardEnabled(context, "$original:$own"))
        assertFalse(InputMethodUtils.parseIsFlorisboardEnabled(context, original))
        assertTrue(InputMethodUtils.parseIsFlorisboardSelected(context, own))
        assertFalse(InputMethodUtils.parseIsFlorisboardSelected(context, original))
    }

    @Test
    fun settingsLinksAreIndependentOfBrowserCategory() {
        val view = Intent(Intent.ACTION_VIEW, Uri.parse("ui://${context.packageName}/settings/about"))
        assertTrue(view.isBranchBoardLink())
        assertTrue(view.addCategory(Intent.CATEGORY_BROWSABLE).isBranchBoardLink())
        assertFalse(view.setData(Uri.parse("content://example/theme.zip")).isBranchBoardLink())
        assertFalse(view.setData(Uri.parse("ui://florisboard/settings/about")).isBranchBoardLink())
    }

    @Test
    fun settingsLinksOnlyMatchThisVariant() {
        fun resolves(host: String): Boolean {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("ui://$host/settings/about"))
                .setPackage(context.packageName)
            return context.packageManager.resolveActivity(intent, PackageManager.MATCH_DEFAULT_ONLY)
                ?.activityInfo?.name == FlorisAppActivity::class.java.name
        }
        assertTrue(resolves(context.packageName))
        assertFalse(resolves("florisboard"))
        listOf(
            "io.github.saksonovdev.branchboard",
            "io.github.saksonovdev.branchboard.beta",
            "io.github.saksonovdev.branchboard.debug",
            "io.github.saksonovdev.branchboard.bench",
        ).filter { it != context.packageName }.forEach { assertFalse(resolves(it)) }
    }
}
