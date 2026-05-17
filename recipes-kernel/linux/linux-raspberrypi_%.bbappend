FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SRC_URI:append = " \
    file://0001-Add-pwm-led-support.patch \
    file://defconfig.cfg \
"

do_configure:append() {
    cat ${WORKDIR}/defconfig.cfg >> ${B}/.config
}