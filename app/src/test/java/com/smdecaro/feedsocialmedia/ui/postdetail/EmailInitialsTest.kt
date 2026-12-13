package com.smdecaro.feedsocialmedia.ui.postdetail

import org.junit.Assert.assertEquals
import org.junit.Test

class EmailInitialsTest {
    @Test
    fun `two words use the first letter of each`() = assertEquals("JD", emailInitials("jane.doe@x.com"))

    @Test
    fun `a single word uses its first two letters`() = assertEquals("EL", emailInitials("eliseo@x.com"))

    @Test
    fun `separators are ignored`() = assertEquals("AB", emailInitials("a_b-c@x.com"))

    @Test
    fun `blank input falls back to a question mark`() = assertEquals("?", emailInitials(""))
}
