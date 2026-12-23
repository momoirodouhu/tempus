package com.eddyizm.tempus.github.utils;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class UpdateUtilTest {

    @Test
    public void minorAndMajorBumpsWithPrereleaseSuffixReturnTrue() {
        assertTrue(UpdateUtil.isRemoteNewer("4.34.0", "v4.35.0-dev-momoiro1"));
        assertTrue(UpdateUtil.isRemoteNewer("v4.35.0-dev-momoiro1", "v5.0.0-dev-momoiro1"));
    }

    @Test
    public void patchBumpWithPrereleaseSuffixReturnsTrue() {
        assertTrue(UpdateUtil.isRemoteNewer("4.35.0", "v4.35.1-dev-momoiro1"));
        assertTrue(UpdateUtil.isRemoteNewer("v4.35.0-dev-momoiro1", "v4.35.1-dev-momoiro1"));
    }

    @Test
    public void sameBaseHigherMomoiroNumberReturnsTrue() {
        assertTrue(UpdateUtil.isRemoteNewer("v4.35.0-dev-momoiro1", "v4.35.0-dev-momoiro2"));
        assertTrue(UpdateUtil.isRemoteNewer("v4.35.0-dev-momoiro9", "v4.35.0-dev-momoiro10"));
    }

    @Test
    public void sameVersionOrDowngradeReturnsFalse() {
        assertFalse(UpdateUtil.isRemoteNewer("v4.35.0-dev-momoiro2", "v4.35.0-dev-momoiro2"));
        assertFalse(UpdateUtil.isRemoteNewer("v4.35.0-dev-momoiro2", "v4.35.0-dev-momoiro1"));
        assertFalse(UpdateUtil.isRemoteNewer("v4.35.0-dev-momoiro1", "v4.34.0-dev-momoiro3"));
    }

    @Test
    public void sameBaseWithoutLocalMomoiroTagReturnsFalse() {
        assertFalse(UpdateUtil.isRemoteNewer("4.35.0", "v4.35.0-dev-momoiro1"));
    }

    @Test
    public void nullOrMalformedInputsReturnFalse() {
        assertFalse(UpdateUtil.isRemoteNewer(null, "v4.35.0-dev-momoiro1"));
        assertFalse(UpdateUtil.isRemoteNewer("4.35.0", null));
        assertFalse(UpdateUtil.isRemoteNewer("", "v4.35.0-dev-momoiro1"));
        assertFalse(UpdateUtil.isRemoteNewer("4.35.0", ""));
        assertFalse(UpdateUtil.isRemoteNewer("invalid", "v4.35.0-dev-momoiro1"));
        assertFalse(UpdateUtil.isRemoteNewer("4.35.0", "invalid"));
    }
}
