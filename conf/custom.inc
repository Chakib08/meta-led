INHERIT += "externalsrc"

EXTERNALSRC_pn-ccsp-led-manager = "${@'${RDK_ROOT_PATH}/rdk/components/custom/ccspledmanager' if (os.path.isdir('${RDK_ROOT_PATH}/rdk/components/custom/ccspledmanager')) else ''}"