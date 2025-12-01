module.exports = {
    recText: function (sourceType, imageSource, successCallback, errorCallback) {
         cordova.exec(successCallback, errorCallback, "Textocr", "recText", [sourceType, imageSource]);
     },download: function (downlink,md5, successCallback, errorCallback) {
         cordova.exec(successCallback, errorCallback, "Textocr", "download", [downlink, md5]);
     },checkpath: function (downlink, successCallback, errorCallback) {
         cordova.exec(successCallback, errorCallback, "Textocr", "checkPath", [downlink]);
     },captureScreen: function (downlink, successCallback, errorCallback) {
         cordova.exec(successCallback, errorCallback, "Textocr", "captureScreen", [downlink]);
     },numberOCR: function (image64, successCallback, errorCallback) {
         cordova.exec(successCallback, errorCallback, "Textocr", "numberOCR", [image64]);
     },cardOCR: function (image64, successCallback, errorCallback) {
        cordova.exec(successCallback, errorCallback, "Textocr", "cardOCR", [image64]);
    },openURL: function (url, successCallback, errorCallback) {
         cordova.exec(successCallback, errorCallback, "Textocr", "openURL", [url]);
     }
 };