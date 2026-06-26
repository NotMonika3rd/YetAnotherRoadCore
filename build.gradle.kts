plugins {
    id("java")
    id("xyz.wagyourtail.unimined") version "1.4.23-kappa"
}

group = "rip.sayori"
version = "1.0-SNAPSHOT"

unimined.minecraft {
    version = "1.12.2"

    mappings.mcp("stable", "39-1.12")

    cleanroom {
        loader("0.5.14-alpha")
    }

    runs.all {
        systemProperty("crl.dev.mixin", "mixins.yarcore.json")
    }

    defaultRemapJar = false

    remap(tasks.jar.get()) {
        mixinRemap {
            enableBaseMixin()
            enableMixinExtra()
        }
    }
}

repositories {
    mavenCentral()
    unimined.curseMaven()
    flatDir {
        dirs("libs")
    }
}

dependencies {
    "modImplementation"(":enhancedarmaments-1.3.0:")
    "modImplementation"("curse.maven:tinkers-antique-1242239:8089154")
    "modImplementation"("curse.maven:mantle-74924:2713386")
}

