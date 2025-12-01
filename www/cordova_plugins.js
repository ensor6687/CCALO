cordova.define('cordova/plugin_list', function(require, exports, module) {
  module.exports = [
    {
      "id": "cordova-plugin-file.DirectoryEntry",
      "file": "plugins/cordova-plugin-file/www/DirectoryEntry.js",
      "pluginId": "cordova-plugin-file",
      "clobbers": [
        "window.DirectoryEntry"
      ]
    },
    {
      "id": "cordova-plugin-file.DirectoryReader",
      "file": "plugins/cordova-plugin-file/www/DirectoryReader.js",
      "pluginId": "cordova-plugin-file",
      "clobbers": [
        "window.DirectoryReader"
      ]
    },
    {
      "id": "cordova-plugin-file.Entry",
      "file": "plugins/cordova-plugin-file/www/Entry.js",
      "pluginId": "cordova-plugin-file",
      "clobbers": [
        "window.Entry"
      ]
    },
    {
      "id": "cordova-plugin-file.File",
      "file": "plugins/cordova-plugin-file/www/File.js",
      "pluginId": "cordova-plugin-file",
      "clobbers": [
        "window.File"
      ]
    },
    {
      "id": "cordova-plugin-file.FileEntry",
      "file": "plugins/cordova-plugin-file/www/FileEntry.js",
      "pluginId": "cordova-plugin-file",
      "clobbers": [
        "window.FileEntry"
      ]
    },
    {
      "id": "cordova-plugin-file.FileError",
      "file": "plugins/cordova-plugin-file/www/FileError.js",
      "pluginId": "cordova-plugin-file",
      "clobbers": [
        "window.FileError"
      ]
    },
    {
      "id": "cordova-plugin-file.FileReader",
      "file": "plugins/cordova-plugin-file/www/FileReader.js",
      "pluginId": "cordova-plugin-file",
      "clobbers": [
        "window.FileReader"
      ]
    },
    {
      "id": "cordova-plugin-file.FileSystem",
      "file": "plugins/cordova-plugin-file/www/FileSystem.js",
      "pluginId": "cordova-plugin-file",
      "clobbers": [
        "window.FileSystem"
      ]
    },
    {
      "id": "cordova-plugin-file.FileUploadOptions",
      "file": "plugins/cordova-plugin-file/www/FileUploadOptions.js",
      "pluginId": "cordova-plugin-file",
      "clobbers": [
        "window.FileUploadOptions"
      ]
    },
    {
      "id": "cordova-plugin-file.FileUploadResult",
      "file": "plugins/cordova-plugin-file/www/FileUploadResult.js",
      "pluginId": "cordova-plugin-file",
      "clobbers": [
        "window.FileUploadResult"
      ]
    },
    {
      "id": "cordova-plugin-file.FileWriter",
      "file": "plugins/cordova-plugin-file/www/FileWriter.js",
      "pluginId": "cordova-plugin-file",
      "clobbers": [
        "window.FileWriter"
      ]
    },
    {
      "id": "cordova-plugin-file.Flags",
      "file": "plugins/cordova-plugin-file/www/Flags.js",
      "pluginId": "cordova-plugin-file",
      "clobbers": [
        "window.Flags"
      ]
    },
    {
      "id": "cordova-plugin-file.LocalFileSystem",
      "file": "plugins/cordova-plugin-file/www/LocalFileSystem.js",
      "pluginId": "cordova-plugin-file",
      "clobbers": [
        "window.LocalFileSystem"
      ],
      "merges": [
        "window"
      ]
    },
    {
      "id": "cordova-plugin-file.Metadata",
      "file": "plugins/cordova-plugin-file/www/Metadata.js",
      "pluginId": "cordova-plugin-file",
      "clobbers": [
        "window.Metadata"
      ]
    },
    {
      "id": "cordova-plugin-file.ProgressEvent",
      "file": "plugins/cordova-plugin-file/www/ProgressEvent.js",
      "pluginId": "cordova-plugin-file",
      "clobbers": [
        "window.ProgressEvent"
      ]
    },
    {
      "id": "cordova-plugin-file.fileSystems",
      "file": "plugins/cordova-plugin-file/www/fileSystems.js",
      "pluginId": "cordova-plugin-file"
    },
    {
      "id": "cordova-plugin-file.requestFileSystem",
      "file": "plugins/cordova-plugin-file/www/requestFileSystem.js",
      "pluginId": "cordova-plugin-file",
      "clobbers": [
        "window.requestFileSystem"
      ]
    },
    {
      "id": "cordova-plugin-file.resolveLocalFileSystemURI",
      "file": "plugins/cordova-plugin-file/www/resolveLocalFileSystemURI.js",
      "pluginId": "cordova-plugin-file",
      "merges": [
        "window"
      ]
    },
    {
      "id": "cordova-plugin-file.isChrome",
      "file": "plugins/cordova-plugin-file/www/browser/isChrome.js",
      "pluginId": "cordova-plugin-file",
      "runs": true
    },
    {
      "id": "cordova-plugin-file.androidFileSystem",
      "file": "plugins/cordova-plugin-file/www/android/FileSystem.js",
      "pluginId": "cordova-plugin-file",
      "merges": [
        "FileSystem"
      ]
    },
    {
      "id": "cordova-plugin-file.fileSystems-roots",
      "file": "plugins/cordova-plugin-file/www/fileSystems-roots.js",
      "pluginId": "cordova-plugin-file",
      "runs": true
    },
    {
      "id": "cordova-plugin-file.fileSystemPaths",
      "file": "plugins/cordova-plugin-file/www/fileSystemPaths.js",
      "pluginId": "cordova-plugin-file",
      "merges": [
        "cordova"
      ],
      "runs": true
    },
    {
      "id": "cordova-plugin-device.device",
      "file": "plugins/cordova-plugin-device/www/device.js",
      "pluginId": "cordova-plugin-device",
      "clobbers": [
        "device"
      ]
    },
    {
      "id": "com.unarin.cordova.beacon.underscorejs",
      "file": "plugins/com.unarin.cordova.beacon/www/lib/underscore-min-1.6.js",
      "pluginId": "com.unarin.cordova.beacon",
      "runs": true
    },
    {
      "id": "com.unarin.cordova.beacon.Q",
      "file": "plugins/com.unarin.cordova.beacon/www/lib/q.min.js",
      "pluginId": "com.unarin.cordova.beacon",
      "runs": true
    },
    {
      "id": "com.unarin.cordova.beacon.LocationManager",
      "file": "plugins/com.unarin.cordova.beacon/www/LocationManager.js",
      "pluginId": "com.unarin.cordova.beacon",
      "merges": [
        "cordova.plugins"
      ]
    },
    {
      "id": "com.unarin.cordova.beacon.Delegate",
      "file": "plugins/com.unarin.cordova.beacon/www/Delegate.js",
      "pluginId": "com.unarin.cordova.beacon",
      "runs": true
    },
    {
      "id": "com.unarin.cordova.beacon.Region",
      "file": "plugins/com.unarin.cordova.beacon/www/model/Region.js",
      "pluginId": "com.unarin.cordova.beacon",
      "runs": true
    },
    {
      "id": "com.unarin.cordova.beacon.Regions",
      "file": "plugins/com.unarin.cordova.beacon/www/Regions.js",
      "pluginId": "com.unarin.cordova.beacon",
      "runs": true
    },
    {
      "id": "com.unarin.cordova.beacon.CircularRegion",
      "file": "plugins/com.unarin.cordova.beacon/www/model/CircularRegion.js",
      "pluginId": "com.unarin.cordova.beacon",
      "runs": true
    },
    {
      "id": "com.unarin.cordova.beacon.BeaconRegion",
      "file": "plugins/com.unarin.cordova.beacon/www/model/BeaconRegion.js",
      "pluginId": "com.unarin.cordova.beacon",
      "runs": true
    },
    {
      "id": "cordova-base64-to-gallery.object.assign-polyfill",
      "file": "plugins/cordova-base64-to-gallery/www/object.assign-polyfill.js",
      "pluginId": "cordova-base64-to-gallery"
    },
    {
      "id": "cordova-base64-to-gallery.base64ToGallery",
      "file": "plugins/cordova-base64-to-gallery/www/base64ToGallery.js",
      "pluginId": "cordova-base64-to-gallery",
      "clobbers": [
        "window.base64ToGallery"
      ]
    },
    {
      "id": "cordova-open-native-settings.Settings",
      "file": "plugins/cordova-open-native-settings/www/settings.js",
      "pluginId": "cordova-open-native-settings",
      "clobbers": [
        "cordova.plugins.settings"
      ]
    },
    {
      "id": "cordova-plugin-android-permissions.Permissions",
      "file": "plugins/cordova-plugin-android-permissions/www/permissions.js",
      "pluginId": "cordova-plugin-android-permissions",
      "clobbers": [
        "cordova.plugins.permissions"
      ]
    },
    {
      "id": "cordova-plugin-appavailability.AppAvailability",
      "file": "plugins/cordova-plugin-appavailability/www/AppAvailability.js",
      "pluginId": "cordova-plugin-appavailability",
      "clobbers": [
        "window.appAvailability"
      ]
    },
    {
      "id": "cordova-plugin-appinfo.AppInfo",
      "file": "plugins/cordova-plugin-appinfo/www/appinfo.js",
      "pluginId": "cordova-plugin-appinfo",
      "merges": [
        "window.appInfo"
      ]
    },
    {
      "id": "cordova-plugin-dialogs.notification",
      "file": "plugins/cordova-plugin-dialogs/www/notification.js",
      "pluginId": "cordova-plugin-dialogs",
      "merges": [
        "navigator.notification"
      ]
    },
    {
      "id": "cordova-plugin-dialogs.notification_android",
      "file": "plugins/cordova-plugin-dialogs/www/android/notification.js",
      "pluginId": "cordova-plugin-dialogs",
      "merges": [
        "navigator.notification"
      ]
    },
    {
      "id": "cordova-plugin-nativestorage.mainHandle",
      "file": "plugins/cordova-plugin-nativestorage/www/mainHandle.js",
      "pluginId": "cordova-plugin-nativestorage",
      "clobbers": [
        "window.NativeStorage"
      ]
    },
    {
      "id": "cordova-plugin-nativestorage.LocalStorageHandle",
      "file": "plugins/cordova-plugin-nativestorage/www/LocalStorageHandle.js",
      "pluginId": "cordova-plugin-nativestorage"
    },
    {
      "id": "cordova-plugin-nativestorage.NativeStorageError",
      "file": "plugins/cordova-plugin-nativestorage/www/NativeStorageError.js",
      "pluginId": "cordova-plugin-nativestorage"
    },
    {
      "id": "cordova-plugin-apprate.AppRate",
      "file": "plugins/cordova-plugin-apprate/www/AppRate.js",
      "pluginId": "cordova-plugin-apprate",
      "clobbers": [
        "AppRate"
      ]
    },
    {
      "id": "cordova-plugin-apprate.locales",
      "file": "plugins/cordova-plugin-apprate/www/locales.js",
      "pluginId": "cordova-plugin-apprate",
      "runs": true
    },
    {
      "id": "cordova-plugin-apprate.storage",
      "file": "plugins/cordova-plugin-apprate/www/storage.js",
      "pluginId": "cordova-plugin-apprate",
      "runs": true
    },
    {
      "id": "cordova-plugin-brightness.Brightness",
      "file": "plugins/cordova-plugin-brightness/www/brightness.js",
      "pluginId": "cordova-plugin-brightness",
      "clobbers": [
        "cordova.plugins.brightness"
      ]
    },
    {
      "id": "cordova-plugin-camera.Camera",
      "file": "plugins/cordova-plugin-camera/www/CameraConstants.js",
      "pluginId": "cordova-plugin-camera",
      "clobbers": [
        "Camera"
      ]
    },
    {
      "id": "cordova-plugin-camera.CameraPopoverOptions",
      "file": "plugins/cordova-plugin-camera/www/CameraPopoverOptions.js",
      "pluginId": "cordova-plugin-camera",
      "clobbers": [
        "CameraPopoverOptions"
      ]
    },
    {
      "id": "cordova-plugin-camera.camera",
      "file": "plugins/cordova-plugin-camera/www/Camera.js",
      "pluginId": "cordova-plugin-camera",
      "clobbers": [
        "navigator.camera"
      ]
    },
    {
      "id": "cordova-plugin-camera.CameraPopoverHandle",
      "file": "plugins/cordova-plugin-camera/www/CameraPopoverHandle.js",
      "pluginId": "cordova-plugin-camera",
      "clobbers": [
        "CameraPopoverHandle"
      ]
    },
    {
      "id": "cordova-plugin-camera-preview.CameraPreview",
      "file": "plugins/cordova-plugin-camera-preview/www/CameraPreview.js",
      "pluginId": "cordova-plugin-camera-preview",
      "clobbers": [
        "CameraPreview"
      ]
    },
    {
      "id": "cordova-plugin-contacts.contacts",
      "file": "plugins/cordova-plugin-contacts/www/contacts.js",
      "pluginId": "cordova-plugin-contacts",
      "clobbers": [
        "navigator.contacts"
      ]
    },
    {
      "id": "cordova-plugin-contacts.Contact",
      "file": "plugins/cordova-plugin-contacts/www/Contact.js",
      "pluginId": "cordova-plugin-contacts",
      "clobbers": [
        "Contact"
      ]
    },
    {
      "id": "cordova-plugin-contacts.convertUtils",
      "file": "plugins/cordova-plugin-contacts/www/convertUtils.js",
      "pluginId": "cordova-plugin-contacts"
    },
    {
      "id": "cordova-plugin-contacts.ContactAddress",
      "file": "plugins/cordova-plugin-contacts/www/ContactAddress.js",
      "pluginId": "cordova-plugin-contacts",
      "clobbers": [
        "ContactAddress"
      ]
    },
    {
      "id": "cordova-plugin-contacts.ContactError",
      "file": "plugins/cordova-plugin-contacts/www/ContactError.js",
      "pluginId": "cordova-plugin-contacts",
      "clobbers": [
        "ContactError"
      ]
    },
    {
      "id": "cordova-plugin-contacts.ContactField",
      "file": "plugins/cordova-plugin-contacts/www/ContactField.js",
      "pluginId": "cordova-plugin-contacts",
      "clobbers": [
        "ContactField"
      ]
    },
    {
      "id": "cordova-plugin-contacts.ContactFindOptions",
      "file": "plugins/cordova-plugin-contacts/www/ContactFindOptions.js",
      "pluginId": "cordova-plugin-contacts",
      "clobbers": [
        "ContactFindOptions"
      ]
    },
    {
      "id": "cordova-plugin-contacts.ContactName",
      "file": "plugins/cordova-plugin-contacts/www/ContactName.js",
      "pluginId": "cordova-plugin-contacts",
      "clobbers": [
        "ContactName"
      ]
    },
    {
      "id": "cordova-plugin-contacts.ContactOrganization",
      "file": "plugins/cordova-plugin-contacts/www/ContactOrganization.js",
      "pluginId": "cordova-plugin-contacts",
      "clobbers": [
        "ContactOrganization"
      ]
    },
    {
      "id": "cordova-plugin-contacts.ContactFieldType",
      "file": "plugins/cordova-plugin-contacts/www/ContactFieldType.js",
      "pluginId": "cordova-plugin-contacts",
      "merges": [
        ""
      ]
    },
    {
      "id": "cordova-plugin-customurlscheme.LaunchMyApp",
      "file": "plugins/cordova-plugin-customurlscheme/www/android/LaunchMyApp.js",
      "pluginId": "cordova-plugin-customurlscheme",
      "clobbers": [
        "window.plugins.launchmyapp"
      ]
    },
    {
      "id": "cordova-plugin-diagnostic.Diagnostic",
      "file": "plugins/cordova-plugin-diagnostic/www/android/diagnostic.js",
      "pluginId": "cordova-plugin-diagnostic",
      "clobbers": [
        "cordova.plugins.diagnostic"
      ]
    },
    {
      "id": "cordova-plugin-geolocation.geolocation",
      "file": "plugins/cordova-plugin-geolocation/www/android/geolocation.js",
      "pluginId": "cordova-plugin-geolocation",
      "clobbers": [
        "navigator.geolocation"
      ]
    },
    {
      "id": "cordova-plugin-geolocation.PositionError",
      "file": "plugins/cordova-plugin-geolocation/www/PositionError.js",
      "pluginId": "cordova-plugin-geolocation",
      "runs": true
    },
    {
      "id": "cordova-plugin-inappbrowser.inappbrowser",
      "file": "plugins/cordova-plugin-inappbrowser/www/inappbrowser.js",
      "pluginId": "cordova-plugin-inappbrowser",
      "clobbers": [
        "cordova.InAppBrowser.open"
      ]
    },
    {
      "id": "cordova-plugin-mobile-ocr.rectext",
      "file": "plugins/cordova-plugin-mobile-ocr/www/rectext.js",
      "pluginId": "cordova-plugin-mobile-ocr",
      "clobbers": [
        "textocr"
      ]
    },
    {
      "id": "cordova-plugin-network-information.network",
      "file": "plugins/cordova-plugin-network-information/www/network.js",
      "pluginId": "cordova-plugin-network-information",
      "clobbers": [
        "navigator.connection",
        "navigator.network.connection"
      ]
    },
    {
      "id": "cordova-plugin-network-information.Connection",
      "file": "plugins/cordova-plugin-network-information/www/Connection.js",
      "pluginId": "cordova-plugin-network-information",
      "clobbers": [
        "Connection"
      ]
    },
    {
      "id": "cordova-plugin-speechrecognition.SpeechRecognition",
      "file": "plugins/cordova-plugin-speechrecognition/www/speechRecognition.js",
      "pluginId": "cordova-plugin-speechrecognition",
      "merges": [
        "window.plugins.speechRecognition"
      ]
    },
    {
      "id": "cordova-plugin-splashscreen.SplashScreen",
      "file": "plugins/cordova-plugin-splashscreen/www/splashscreen.js",
      "pluginId": "cordova-plugin-splashscreen",
      "clobbers": [
        "navigator.splashscreen"
      ]
    },
    {
      "id": "cordova-plugin-statusbar.statusbar",
      "file": "plugins/cordova-plugin-statusbar/www/statusbar.js",
      "pluginId": "cordova-plugin-statusbar",
      "clobbers": [
        "window.StatusBar"
      ]
    },
    {
      "id": "es6-promise-plugin.Promise",
      "file": "plugins/es6-promise-plugin/www/promise.js",
      "pluginId": "es6-promise-plugin",
      "runs": true
    },
    {
      "id": "cordova-plugin-x-socialsharing.SocialSharing",
      "file": "plugins/cordova-plugin-x-socialsharing/www/SocialSharing.js",
      "pluginId": "cordova-plugin-x-socialsharing",
      "clobbers": [
        "window.plugins.socialsharing"
      ]
    },
    {
      "id": "ctbc-plugin-apple-wallet.CtbcAppleWallet",
      "file": "plugins/ctbc-plugin-apple-wallet/www/CtbcAppleWallet.js",
      "pluginId": "ctbc-plugin-apple-wallet",
      "clobbers": [
        "cordova.plugins.CtbcAppleWallet"
      ]
    },
    {
      "id": "ctbc-plugin-arxan.arxan",
      "file": "plugins/ctbc-plugin-arxan/www/arxan.js",
      "pluginId": "ctbc-plugin-arxan",
      "clobbers": [
        "window.arxan"
      ]
    },
    {
      "id": "ctbc-plugin-device-util.DeviceUtil",
      "file": "plugins/ctbc-plugin-device-util/www/deviceUtil.js",
      "pluginId": "ctbc-plugin-device-util",
      "clobbers": [
        "window.deviceUtil"
      ]
    },
    {
      "id": "ctbc-plugin-zbar.ZBarCDVPlugin",
      "file": "plugins/ctbc-plugin-zbar/www/ZBarCDVPlugin.js",
      "pluginId": "ctbc-plugin-zbar",
      "clobbers": [
        "window.ZBarCDVPlugin"
      ]
    },
    {
      "id": "de.appplant.cordova.plugin.local-notification.LocalNotification",
      "file": "plugins/de.appplant.cordova.plugin.local-notification/www/local-notification.js",
      "pluginId": "de.appplant.cordova.plugin.local-notification",
      "clobbers": [
        "cordova.plugins.notification.local",
        "plugin.notification.local"
      ]
    },
    {
      "id": "de.appplant.cordova.plugin.local-notification.LocalNotification.Core",
      "file": "plugins/de.appplant.cordova.plugin.local-notification/www/local-notification-core.js",
      "pluginId": "de.appplant.cordova.plugin.local-notification",
      "clobbers": [
        "cordova.plugins.notification.local.core",
        "plugin.notification.local.core"
      ]
    },
    {
      "id": "de.appplant.cordova.plugin.local-notification.LocalNotification.Util",
      "file": "plugins/de.appplant.cordova.plugin.local-notification/www/local-notification-util.js",
      "pluginId": "de.appplant.cordova.plugin.local-notification",
      "merges": [
        "cordova.plugins.notification.local.core",
        "plugin.notification.local.core"
      ]
    },
    {
      "id": "info.protonet.appgroupsuserdefaults.AppGroupsUserDefaults",
      "file": "plugins/info.protonet.appgroupsuserdefaults/www/app_groups_user_defaults.js",
      "pluginId": "info.protonet.appgroupsuserdefaults",
      "clobbers": [
        "AppGroupsUserDefaults"
      ]
    },
    {
      "id": "ionic-plugin-keyboard.keyboard",
      "file": "plugins/ionic-plugin-keyboard/www/android/keyboard.js",
      "pluginId": "ionic-plugin-keyboard",
      "clobbers": [
        "cordova.plugins.Keyboard"
      ],
      "runs": true
    },
    {
      "id": "phonegap-plugin-mobile-accessibility.mobile-accessibility",
      "file": "plugins/phonegap-plugin-mobile-accessibility/www/mobile-accessibility.js",
      "pluginId": "phonegap-plugin-mobile-accessibility",
      "clobbers": [
        "window.MobileAccessibility"
      ]
    },
    {
      "id": "phonegap-plugin-mobile-accessibility.MobileAccessibilityNotifications",
      "file": "plugins/phonegap-plugin-mobile-accessibility/www/MobileAccessibilityNotifications.js",
      "pluginId": "phonegap-plugin-mobile-accessibility",
      "clobbers": [
        "MobileAccessibilityNotifications"
      ]
    },
    {
      "id": "phonegap-plugin-push.PushNotification",
      "file": "plugins/phonegap-plugin-push/www/push.js",
      "pluginId": "phonegap-plugin-push",
      "clobbers": [
        "PushNotification"
      ]
    },
    {
      "id": "ctbc-plugin-fido.fido",
      "file": "plugins/ctbc-plugin-fido/www/fido.js",
      "pluginId": "ctbc-plugin-fido",
      "clobbers": [
        "window.fido"
      ]
    },
    {
      "id": "ctbc-plugin-googlepay.GooglePay",
      "file": "plugins/ctbc-plugin-googlepay/www/GooglePay.js",
      "pluginId": "ctbc-plugin-googlepay",
      "clobbers": [
        "cordova.plugins.GooglePay"
      ]
    },
    {
      "id": "com.ctbc.plugin.signing.ctbc-plugin-signing",
      "file": "plugins/com.ctbc.plugin.signing/www/ctbc-plugin-signing.js",
      "pluginId": "com.ctbc.plugin.signing",
      "clobbers": [
        "cordova.plugins.SigningBoard"
      ]
    },
    {
      "id": "com.ctbc.tw.plugin.gtm.GTMPlugin",
      "file": "plugins/com.ctbc.tw.plugin.gtm/www/GTMPlugin.js",
      "pluginId": "com.ctbc.tw.plugin.gtm",
      "clobbers": [
        "cordova.plugins.GTMPlugin"
      ]
    },
    {
      "id": "com.ctbc.tw.plugin.mid.MIDPlugin",
      "file": "plugins/com.ctbc.tw.plugin.mid/www/MIDPlugin.js",
      "pluginId": "com.ctbc.tw.plugin.mid",
      "clobbers": [
        "cordova.plugins.MIDPlugin"
      ]
    },
    {
      "id": "com.ctbc.tw.plugin.smsuserconsent.SMSUserConsent",
      "file": "plugins/com.ctbc.tw.plugin.smsuserconsent/www/SMSUserConsent.js",
      "pluginId": "com.ctbc.tw.plugin.smsuserconsent",
      "clobbers": [
        "cordova.plugins.SMSUserConsent"
      ]
    },
    {
      "id": "cordova-plugin-privacyscreen.PrivacyScreenPlugin",
      "file": "plugins/cordova-plugin-privacyscreen/www/PrivacyScreenPlugin.js",
      "pluginId": "cordova-plugin-privacyscreen",
      "clobbers": [
        "window.PrivacyScreenPlugin"
      ]
    },
    {
      "id": "cordova-plugin-chooser.Chooser",
      "file": "plugins/cordova-plugin-chooser/www/chooser.js",
      "pluginId": "cordova-plugin-chooser",
      "clobbers": [
        "chooser"
      ]
    },
    {
      "id": "cordova-plugin-pincheck.PinCheck",
      "file": "plugins/cordova-plugin-pincheck/www/PinCheck.js",
      "pluginId": "cordova-plugin-pincheck",
      "clobbers": [
        "cordova.plugins.PinCheck"
      ]
    },
    {
      "id": "cordova-plugin-advanced-http.cookie-handler",
      "file": "plugins/cordova-plugin-advanced-http/www/cookie-handler.js",
      "pluginId": "cordova-plugin-advanced-http"
    },
    {
      "id": "cordova-plugin-advanced-http.dependency-validator",
      "file": "plugins/cordova-plugin-advanced-http/www/dependency-validator.js",
      "pluginId": "cordova-plugin-advanced-http"
    },
    {
      "id": "cordova-plugin-advanced-http.error-codes",
      "file": "plugins/cordova-plugin-advanced-http/www/error-codes.js",
      "pluginId": "cordova-plugin-advanced-http"
    },
    {
      "id": "cordova-plugin-advanced-http.global-configs",
      "file": "plugins/cordova-plugin-advanced-http/www/global-configs.js",
      "pluginId": "cordova-plugin-advanced-http"
    },
    {
      "id": "cordova-plugin-advanced-http.helpers",
      "file": "plugins/cordova-plugin-advanced-http/www/helpers.js",
      "pluginId": "cordova-plugin-advanced-http"
    },
    {
      "id": "cordova-plugin-advanced-http.js-util",
      "file": "plugins/cordova-plugin-advanced-http/www/js-util.js",
      "pluginId": "cordova-plugin-advanced-http"
    },
    {
      "id": "cordova-plugin-advanced-http.local-storage-store",
      "file": "plugins/cordova-plugin-advanced-http/www/local-storage-store.js",
      "pluginId": "cordova-plugin-advanced-http"
    },
    {
      "id": "cordova-plugin-advanced-http.lodash",
      "file": "plugins/cordova-plugin-advanced-http/www/lodash.js",
      "pluginId": "cordova-plugin-advanced-http"
    },
    {
      "id": "cordova-plugin-advanced-http.messages",
      "file": "plugins/cordova-plugin-advanced-http/www/messages.js",
      "pluginId": "cordova-plugin-advanced-http"
    },
    {
      "id": "cordova-plugin-advanced-http.ponyfills",
      "file": "plugins/cordova-plugin-advanced-http/www/ponyfills.js",
      "pluginId": "cordova-plugin-advanced-http"
    },
    {
      "id": "cordova-plugin-advanced-http.public-interface",
      "file": "plugins/cordova-plugin-advanced-http/www/public-interface.js",
      "pluginId": "cordova-plugin-advanced-http"
    },
    {
      "id": "cordova-plugin-advanced-http.tough-cookie",
      "file": "plugins/cordova-plugin-advanced-http/www/umd-tough-cookie.js",
      "pluginId": "cordova-plugin-advanced-http"
    },
    {
      "id": "cordova-plugin-advanced-http.url-util",
      "file": "plugins/cordova-plugin-advanced-http/www/url-util.js",
      "pluginId": "cordova-plugin-advanced-http"
    },
    {
      "id": "cordova-plugin-advanced-http.http",
      "file": "plugins/cordova-plugin-advanced-http/www/advanced-http.js",
      "pluginId": "cordova-plugin-advanced-http",
      "clobbers": [
        "cordova.plugin.http"
      ]
    },
    {
      "id": "cordova-plugin-ixtein.plugin",
      "file": "plugins/cordova-plugin-ixtein/www/plugin.js",
      "pluginId": "cordova-plugin-ixtein",
      "clobbers": [
        "MainPlugin"
      ]
    },
    {
      "id": "cordova-plugin-ctbc-file-transfer.FileTransferError",
      "file": "plugins/cordova-plugin-ctbc-file-transfer/www/FileTransferError.js",
      "pluginId": "cordova-plugin-ctbc-file-transfer",
      "clobbers": [
        "window.FileTransferError"
      ]
    },
    {
      "id": "cordova-plugin-ctbc-file-transfer.FileTransfer",
      "file": "plugins/cordova-plugin-ctbc-file-transfer/www/FileTransfer.js",
      "pluginId": "cordova-plugin-ctbc-file-transfer",
      "clobbers": [
        "window.FileTransfer"
      ]
    },
    {
      "id": "cordova-plugin-ctbc-zip.Zip",
      "file": "plugins/cordova-plugin-ctbc-zip/zip.js",
      "pluginId": "cordova-plugin-ctbc-zip",
      "clobbers": [
        "zip"
      ]
    },
    {
      "id": "com.ctbc.tw.plugin.vibration.VibrationPlugin",
      "file": "plugins/com.ctbc.tw.plugin.vibration/www/Vibration.js",
      "pluginId": "com.ctbc.tw.plugin.vibration",
      "clobbers": [
        "window.Vibration"
      ]
    },
    {
      "id": "cordova-plugin-device-motion.accelerometer",
      "file": "plugins/cordova-plugin-device-motion/www/accelerometer.js",
      "pluginId": "cordova-plugin-device-motion",
      "clobbers": [
        "navigator.accelerometer"
      ]
    },
    {
      "id": "ctbc-plugin-jose.JOSEPlugin",
      "file": "plugins/ctbc-plugin-jose/www/JOSEPlugin.js",
      "pluginId": "ctbc-plugin-jose",
      "clobbers": [
        "cordova.plugins.JOSEPlugin"
      ]
    },
    {
      "id": "com.egoo.xchatplugin.XChatPlugin",
      "file": "plugins/com.egoo.xchatplugin/www/XChatPlugin.js",
      "pluginId": "com.egoo.xchatplugin",
      "clobbers": [
        "XChatPlugin"
      ]
    },
    {
      "id": "cordova-plugin-wkwebview-cookies.WKWebViewCookies",
      "file": "plugins/cordova-plugin-wkwebview-cookies/www/wkwebview-cookies.js",
      "pluginId": "cordova-plugin-wkwebview-cookies",
      "clobbers": [
        "window.WKWebViewCookies"
      ]
    },
    {
      "id": "cordova-phone-call-trap.PhoneCallTrap",
      "file": "plugins/cordova-phone-call-trap/www/PhoneCallTrap.js",
      "pluginId": "cordova-phone-call-trap",
      "clobbers": [
        "window.PhoneCallTrap"
      ]
    }
  ];
  module.exports.metadata = {
    "cordova-plugin-file": "6.0.2",
    "cordova-plugin-device": "2.0.3",
    "com.unarin.cordova.beacon": "3.6.0",
    "cordova-base64-to-gallery": "4.1.1",
    "cordova-custom-config": "5.1.0",
    "cordova-open-native-settings": "1.5.2",
    "cordova-plugin-android-permissions": "1.0.0",
    "cordova-plugin-app-event": "1.2.1",
    "cordova-plugin-appavailability": "0.4.2",
    "cordova-plugin-appinfo": "2.1.2",
    "cordova-plugin-dialogs": "2.0.2",
    "cordova-plugin-nativestorage": "2.2.1",
    "cordova-plugin-apprate": "1.5.0",
    "cordova-plugin-brightness": "0.1.5",
    "cordova-plugin-camera": "3.0.0",
    "cordova-plugin-camera-preview": "0.11.2",
    "cordova-plugin-contacts": "3.0.1",
    "cordova-plugin-customurlscheme": "4.3.0",
    "cordova-plugin-diagnostic": "3.7.2",
    "cordova-plugin-geolocation": "3.0.0",
    "cordova-plugin-inappbrowser": "4.0.0-dev-ctbc",
    "cordova-plugin-mobile-ocr": "3.1.1",
    "cordova-plugin-network-information": "1.3.3",
    "cordova-plugin-privacyscreen": "0.3.1.1",
    "cordova-plugin-speechrecognition": "1.1.2",
    "cordova-plugin-splashscreen": "3.2.2",
    "cordova-plugin-statusbar": "2.4.1",
    "cordova-plugin-wkwebviewxhrfix": "0.1.0",
    "es6-promise-plugin": "4.1.0",
    "cordova-plugin-x-socialsharing": "5.1.8",
    "ctbc-plugin-apple-wallet": "1.0.0",
    "ctbc-plugin-arxan": "1.0.0",
    "ctbc-plugin-device-util": "1.0.0",
    "ctbc-plugin-linekit": "1.0.0",
    "ctbc-plugin-zbar": "1.0.0",
    "de.appplant.cordova.plugin.local-notification": "0.8.5",
    "info.protonet.appgroupsuserdefaults": "0.0.1",
    "ionic-plugin-keyboard": "2.2.1",
    "phonegap-plugin-mobile-accessibility": "1.0.5-dev",
    "phonegap-plugin-push": "2.1.3.1",
    "ctbc-plugin-fido": "1.0.0",
    "ctbc-plugin-googlepay": "1.0.0",
    "cordova-plugin-wkwebview-inputfocusfix-ios13": "1.0.6",
    "com.ctbc.plugin.signing": "1.0.0",
    "com.ctbc.tw.plugin.gtm": "1.0.0",
    "com.ctbc.tw.plugin.mid": "1.0.0",
    "com.ctbc.tw.plugin.smsuserconsent": "1.0.0",
    "cordova-plugin-chooser": "1.3.1",
    "cordova-plugin-pincheck": "0.0.6",
    "cordova-plugin-advanced-http": "3.2.1",
    "cordova-plugin-ixtein": "2.1.9",
    "cordova-plugin-ctbc-file-transfer": "1.7.1",
    "cordova-plugin-ctbc-zip": "3.1.0",
    "cordova-plugin-vibration": "3.1.1",
    "com.ctbc.tw.plugin.vibration": "1.0.0",
    "cordova-plugin-device-motion": "3.0.0",
    "ctbc-plugin-jose": "1.0.0",
    "com.egoo.xchatplugin": "2.0.25.20250112",
    "cordova-plugin-wkwebview-cookies": "1.0.1",
    "cordova-phone-call-trap": "0.1.3"
  };
});