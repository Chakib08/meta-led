SUMMARY = "LED HAL Test Application for RDK Broadband"
DESCRIPTION = "Comprehensive test suite for LED HAL library functionality"
HOMEPAGE = "https://gitlab.com/rdkb-dev/hal/hal_led"
LICENSE = "CLOSED"
SECTION = "console"

# Reuse the same source as hal-led
SRCREV = "${AUTOREV}"
SRC_URI = "git://gitlab.com/rdkb-dev/hal/hal_led.git;protocol=https;branch=main"

S = "${WORKDIR}/git"

inherit cmake

# Depend on the hal-led library
DEPENDS = "hal-led"

# Compile led_test manually
do_compile() {
    cd ${B}
    ${CC} ${CFLAGS} -I${STAGING_INCDIR} ${LDFLAGS} \
        -o led_test \
        ${S}/test/led_test.c \
        -L${STAGING_LIBDIR} -lled_hal
}

do_install() {
    install -d ${D}${bindir}
    install -m 0755 ${B}/led_test ${D}${bindir}/
}

FILES:${PN} = "${bindir}/led_test"

# Ensure runtime dependency on the library
RDEPENDS:${PN} = "hal-led"
