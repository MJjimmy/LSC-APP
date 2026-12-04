package com.example.lsc_app

import org.junit.Assert.*
import org.junit.Test

class AppRoutesTest {
    @Test fun createAccountOpensRegistrationDirectly() {
        assertEquals("https://lsc-tkf1.onrender.com/register.php?app=android", AppRoutes.authUrl(true))
    }
    @Test fun existingAccountOpensSignInDirectly() {
        assertEquals("https://lsc-tkf1.onrender.com/login.php?app=android", AppRoutes.authUrl(false))
    }
    @Test fun helpOpensSharedPageInAndroidMode() {
        assertEquals("https://lsc-tkf1.onrender.com/help.php?app=android", AppRoutes.helpUrl())
    }
    @Test fun helpIsNotALandingPage() {
        assertFalse(AppRoutes.isLandingPage("https://lsc-tkf1.onrender.com/help.php"))
        assertFalse(AppRoutes.isLandingPage(AppRoutes.helpUrl()))
    }
    @Test fun websiteLandingRoutesReturnToNativeWelcome() {
        assertTrue(AppRoutes.isLandingPage("https://lsc-tkf1.onrender.com/"))
        assertTrue(AppRoutes.isLandingPage("https://lsc-tkf1.onrender.com/index.php?logged_out=1"))
    }
    @Test fun applicationPagesStayInsideTheApp() {
        assertFalse(AppRoutes.isLandingPage("https://lsc-tkf1.onrender.com/dashboard.php"))
        assertFalse(AppRoutes.isLandingPage("https://lsc-tkf1.onrender.com/login.php?app=android"))
        assertFalse(AppRoutes.isLandingPage("https://lsc-tkf1.onrender.com/register.php?app=android"))
    }
}
