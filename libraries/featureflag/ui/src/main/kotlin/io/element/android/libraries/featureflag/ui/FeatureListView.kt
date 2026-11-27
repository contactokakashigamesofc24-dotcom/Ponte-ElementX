/*
 * Copyright (c) 2025 Element Creations Ltd.
 * Copyright 2023-2025 New Vector Ltd.
 *
 * SPDX-License-Identifier: AGPL-3.0-only OR LicenseRef-Element-Commercial.
 * Please see LICENSE files in the repository root for full details.
 */

package io.element.android.libraries.featureflag.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import io.element.android.libraries.designsystem.components.preferences.PreferenceCheckbox
import io.element.android.libraries.designsystem.preview.ElementPreview
import io.element.android.libraries.designsystem.preview.PreviewsDayNight
import io.element.android.libraries.featureflag.ui.model.FeatureUiModel
import io.element.android.libraries.featureflag.ui.model.aFeatureUiModelList
import kotlinx.collections.immutable.ImmutableList

@Composable
fun FeatureListView(
    features: ImmutableList<FeatureUiModel>,
    onCheckedChange: (FeatureUiModel, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
    ) {
        features.forEach { feature ->
            fun onCheckedChange(isChecked: Boolean) {
                onCheckedChange(feature, isChecked)
            }

            FeaturePreferenceView(feature = feature, onCheckedChange = ::onCheckedChange)
        }
    }
}

@Composable
private fun FeaturePreferenceView(
    feature: FeatureUiModel,
    onCheckedChange: (Boolean) -> Unit,
) {
    val title = when (feature.key) {
        "feature.showBlockedUsersDetails" -> stringResource(R.string.ff_show_blocked_title)
        "feature.syncOnPush" -> stringResource(R.string.ff_sync_on_push_title)
        "feature.onlySignedDeviceIsolationMode" -> stringResource(R.string.ff_signed_device_title)
        "feature.print_logs_to_logcat" -> stringResource(R.string.ff_print_logs_title)
        "feature.selectable_media_quality" -> stringResource(R.string.ff_media_quality_title)
        "feature.thread_timeline" -> stringResource(R.string.ff_threads_title)
        "feature.multi_account" -> stringResource(R.string.ff_multi_account_title)
        "feature.qr_code_login" -> stringResource(R.string.ff_qr_login_title)
        "feature.allow_black_theme" -> stringResource(R.string.ff_black_theme_title)
        "feature.validate_network_when_scheduling_notification_fetching" -> stringResource(R.string.ff_validate_network_title)
        "feature.jump_to_unread" -> stringResource(R.string.ff_jump_unread_title)
        "feature.slash_command" -> stringResource(R.string.ff_slash_commands_title)
        "feature.automatic_back_pagination" -> stringResource(R.string.ff_auto_pagination_title)
        "feature.unread_indicator_count" -> stringResource(R.string.ff_unread_count_title)
        "feature.send_gallery_messages" -> stringResource(R.string.ff_gallery_title)
        "feature.knock" -> stringResource(R.string.ff_knock_title)
        "feature.message_search" -> stringResource(R.string.ff_message_search_title)
        "feature.new_timeline_event_renderer" -> stringResource(R.string.ff_new_renderer_title)
        "feature.native_call" -> stringResource(R.string.ff_native_calls_title)
        "feature.receive_notifications_from_other_signed_in_accounts" -> stringResource(R.string.ff_other_accounts_notifications_title)
        "feature.timeline_animations" -> stringResource(R.string.ff_timeline_animations_title)
        else -> feature.title
    }
    val description = when (feature.key) {
        "feature.showBlockedUsersDetails" -> stringResource(R.string.ff_show_blocked_description)
        "feature.syncOnPush" -> stringResource(R.string.ff_sync_on_push_description)
        "feature.onlySignedDeviceIsolationMode" -> stringResource(R.string.ff_signed_device_description)
        "feature.print_logs_to_logcat" -> stringResource(R.string.ff_print_logs_description)
        "feature.selectable_media_quality" -> stringResource(R.string.ff_media_quality_description)
        "feature.thread_timeline" -> stringResource(R.string.ff_threads_description)
        "feature.multi_account" -> stringResource(R.string.ff_multi_account_description)
        "feature.qr_code_login" -> stringResource(R.string.ff_qr_login_description)
        "feature.allow_black_theme" -> stringResource(R.string.ff_black_theme_description)
        "feature.validate_network_when_scheduling_notification_fetching" -> stringResource(R.string.ff_validate_network_description)
        "feature.jump_to_unread" -> stringResource(R.string.ff_jump_unread_description)
        "feature.slash_command" -> stringResource(R.string.ff_slash_commands_description)
        "feature.automatic_back_pagination" -> stringResource(R.string.ff_auto_pagination_description)
        "feature.unread_indicator_count" -> stringResource(R.string.ff_unread_count_description)
        "feature.send_gallery_messages" -> stringResource(R.string.ff_gallery_description)
        "feature.knock" -> stringResource(R.string.ff_knock_description)
        "feature.message_search" -> stringResource(R.string.ff_message_search_description)
        "feature.new_timeline_event_renderer" -> stringResource(R.string.ff_new_renderer_description)
        "feature.native_call" -> stringResource(R.string.ff_native_calls_description)
        "feature.receive_notifications_from_other_signed_in_accounts" -> stringResource(R.string.ff_other_accounts_notifications_description)
        "feature.timeline_animations" -> stringResource(R.string.ff_timeline_animations_description)
        else -> feature.description
    }
    PreferenceCheckbox(
        title = title,
        supportingText = description,
        isChecked = feature.isEnabled,
        onCheckedChange = onCheckedChange
    )
}

@PreviewsDayNight
@Composable
internal fun FeatureListViewPreview() = ElementPreview {
    FeatureListView(
        features = aFeatureUiModelList(),
        onCheckedChange = { _, _ -> }
    )
}
