/*
 * Copyright (c) 2025 Element Creations Ltd.
 * Copyright 2025 New Vector Ltd.
 *
 * SPDX-License-Identifier: AGPL-3.0-only OR LicenseRef-Element-Commercial.
 * Please see LICENSE files in the repository root for full details.
 */

package io.element.android.features.preferences.impl.developer.tracing

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import io.element.android.features.preferences.impl.R
import io.element.android.libraries.designsystem.components.preferences.DropdownOption

enum class LogLevelItem : DropdownOption {
    ERROR {
        @Composable
        override fun getText(): String = stringResource(R.string.developer_log_level_error)
    },
    WARN {
        @Composable
        override fun getText(): String = stringResource(R.string.developer_log_level_warn)
    },
    INFO {
        @Composable
        override fun getText(): String = stringResource(R.string.developer_log_level_info)
    },
    DEBUG {
        @Composable
        override fun getText(): String = stringResource(R.string.developer_log_level_debug)
    },
    TRACE {
        @Composable
        override fun getText(): String = stringResource(R.string.developer_log_level_trace)
    }
}
