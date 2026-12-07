package com.example.camui

import org.junit.Assert.assertEquals
import org.junit.Test

class NightShotFramePlanTest {
    @Test fun supportedDurationsUseRequestedFrameCounts() {
        assertEquals(48, NightShotFramePlan.targetFrames(3))
        assertEquals(70, NightShotFramePlan.targetFrames(5))
        assertEquals(100, NightShotFramePlan.targetFrames(10))
    }

    @Test fun durationsOutsideTheSupportedRangeAreClamped() {
        assertEquals(48, NightShotFramePlan.targetFrames(0))
        assertEquals(100, NightShotFramePlan.targetFrames(30))
    }
}
