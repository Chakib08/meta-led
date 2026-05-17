SUMMARY = "LED Hardware Abstraction Layer for RDK Broadband"
DESCRIPTION = "Provides LED control interface for Raspberry Pi GPIO PWM pins"
HOMEPAGE = "https://gitlab.com/rdkb-dev/hal/hal_led"
LICENSE = "CLOSED"
SECTION = "libs"

SRC_URI = "git://gitlab.com/rdkb-dev/hal/hal_led.git;protocol=https;branch=main"
SRCREV = "${AUTOREV}"

S = "${WORKDIR}/git"

inherit cmake

# Ensure CMake finds the files correctly
EXTRA_OECMAKE = ""

# This recipe builds only the led_hal library and headers
# Applications are built by separate recipes (led-app.bb, led-test.bb)

do_install:append() {
    # Install pkg-config file
    install -d ${D}${libdir}/pkgconfig
    install -m 0644 ${B}/led-hal.pc ${D}${libdir}/pkgconfig/
}

# Package the library
FILES:${PN} = "${libdir}/libled_hal.so*"
FILES:${PN}-dev = "${includedir}/led_hal.h ${libdir}/pkgconfig/led-hal.pc ${libdir}/libled_hal.a"
FILES:${PN}-staticdev = "${libdir}/libled_hal.a"

# Dependencies
PROVIDES = "virtual/led-hal"
RPROVIDES:${PN} = "virtual/led-hal"
