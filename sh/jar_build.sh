#!/usr/bin/env bash

set -euo pipefail


# -----------------------------------------------------------------------------

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_DIR="$(cd "$SCRIPT_DIR/.." && pwd)"

cd "$PROJECT_DIR"


DIST_FOLDER="_dist"
JAR_FOLDER="$DIST_FOLDER/jar"
FOLDER_WITH_FILES_FOR_JAR="sh/for_jar"
RELEASE_FOLDER="$JAR_FOLDER/saturday"

# -----------------------------------------------------------------------------

REVISION="$(
    mvn help:evaluate \
        -Dexpression=project.version \
        -q \
        -DforceStdout
)"

echo "Building Saturday version: $REVISION"

rm -rf "$JAR_FOLDER"

mkdir -p "$RELEASE_FOLDER"

# -----------------------------------------------------------------------------

echo "Building application..."
mvn clean install

echo "Copying application..."
cp "app/target/app.jar" "$RELEASE_FOLDER/app.jar"

# -----------------------------------------------------------------------------

npm run build --prefix "./frontend"

# -----------------------------------------------------------------------------

mkdir -p "$RELEASE_FOLDER/config"

cp -a "config/for_build/." "$RELEASE_FOLDER/config/"


# -----------------------------------------------------------------------------

mkdir -p "$RELEASE_FOLDER/dashboard_static"

cp -a "dashboard_static/." "$RELEASE_FOLDER/dashboard_static/"


# -----------------------------------------------------------------------------

mkdir -p  "$RELEASE_FOLDER/data"

# -----------------------------------------------------------------------------

mkdir -p "$RELEASE_FOLDER/demo"

cp "demo/demo.zip" "$RELEASE_FOLDER/demo/"

# -----------------------------------------------------------------------------

mkdir -p "$RELEASE_FOLDER/log/script"

# -----------------------------------------------------------------------------

mkdir -p "$RELEASE_FOLDER/lib"

cp -a "lib/stylua" "$RELEASE_FOLDER/lib/"
cp "lib/userset.jar" "$RELEASE_FOLDER/lib/"

# -----------------------------------------------------------------------------

mkdir -p "$RELEASE_FOLDER/plugins"

copy_plugin() {
    local plugin="$1"
    local plugin_source="$2"
    local plugin_target="$3"

    mkdir -p "$plugin_target"

    if [[ -f "$plugin_source/target/$plugin-plugin.jar" ]]; then
        cp "$plugin_source/target/$plugin-plugin.jar" \
            "$plugin_target/"
    fi

    if [[ -d "$plugin_source/for_build" ]]; then
        cp -a "$plugin_source/for_build/." \
            "$plugin_target/"
    fi
}

for plugin in \
    cache \
    db \
    http-client \
    json \
    locker \
    now \
    timer \
    serial \
    event-bus \
    command-bus
do
    copy_plugin "$plugin" "../saturday-plugins/$plugin" "$RELEASE_FOLDER/plugins/$plugin"
done


# COPY TG PLUGIN
copy_plugin "a-telegram-bot" "../a-telegram-bot-saturday-plugin/" "$RELEASE_FOLDER/plugins/tg"



# -----------------------------------------------------------------------------

mkdir -p "$RELEASE_FOLDER/template"

cp -a "template/." "$RELEASE_FOLDER/template/"


# -----------------------------------------------------------------------------

mkdir -p "$RELEASE_FOLDER/www"

cp -a "messages" "$RELEASE_FOLDER/"

cp -a "www/static" "$RELEASE_FOLDER/www/static"

cp -a "www/pages" "$RELEASE_FOLDER/www/pages"


# -----------------------------------------------------------------------------


cp "$FOLDER_WITH_FILES_FOR_JAR/start.sh" "$RELEASE_FOLDER/start.sh"
cp "$FOLDER_WITH_FILES_FOR_JAR/userset.sh" "$RELEASE_FOLDER/userset.sh"
cp "$FOLDER_WITH_FILES_FOR_JAR/userset.bat" "$RELEASE_FOLDER/userset.bat"
cp "$FOLDER_WITH_FILES_FOR_JAR/start.bat" "$RELEASE_FOLDER/start.bat"
