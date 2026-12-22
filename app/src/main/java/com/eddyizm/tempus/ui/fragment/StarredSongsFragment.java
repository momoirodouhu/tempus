package com.eddyizm.tempus.ui.fragment;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;

import com.eddyizm.tempus.util.Constants;

/**
 * Dedicated "Starred tracks" screen. It reuses the shared song-list page and injects its media
 * type, so it can be opened directly from the bottom navigation bar with no navigation arguments.
 */
@UnstableApi
public class StarredSongsFragment extends SongListPageFragment {
    @Nullable
    @Override
    protected Bundle prepareArgs(@Nullable Bundle args) {
        Bundle prepared = args == null ? new Bundle() : new Bundle(args);
        prepared.putString(Constants.MEDIA_STARRED, Constants.MEDIA_STARRED);
        return prepared;
    }
}
