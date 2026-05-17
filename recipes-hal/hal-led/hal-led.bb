SUMMARY = "LED Hardware Abstraction Layer for RDK Broadband"
DESCRIPTION = "Provides LED control interface for Raspberry Pi GPIO PWM pins"
HOMEPAGE = "https://gitlab.com/rdkb-dev/hal/hal_led"
LICENSE = "CLOSED"
SECTION = "libs"

SRC_URI = "git://gitlab.com/rdkb-dev/hal/hal_led.git;protocol=https;branch=main"
SRCREV = "2b8d916ce8294d796b9d6f0b2bb7ab43826065cb"
PV = "1.0+git${SRCPV}"

S = "${WORKDIR}/git"

inherit cmake

# Build only the library, not the applications
# Applications are built by separate recipes (led-app.bb, led-test.bb)
EXTRA_OECMAKE = "-DBUILD_APP=OFF -DBUILD_TEST=OFF"

# This recipe builds only the led_hal library and headers
# Applications are built by separate recipes (led-app.bb, led-test.bb)

do_install:append() {
    # Install pkg-config file
    install -d ${D}${libdir}/pkgconfig
    install -m 0644 ${B}/led-hal.pc ${D}${libdir}/pkgconfig/
}

# Package the library - ensure .so* files are included
FILES:${PN} = "${libdir}/libled_hal.so ${libdir}/libled_hal.so.*"
FILES:${PN}-dev = "${includedir}/led_hal.h ${libdir}/pkgconfig/led-hal.pc"
FILES:${PN}-staticdev = "${libdir}/libled_hal.a"

# Ensure library packages are created
AUTOLOAD_PACKAGE_LIBS = "1"

# Dependencies
PROVIDES = "virtual/led-hal"
RPROVIDES:${PN} = "virtual/led-hal"
