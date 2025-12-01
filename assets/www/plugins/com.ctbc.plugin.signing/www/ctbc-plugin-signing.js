cordova.define("com.ctbc.plugin.signing.ctbc-plugin-signing", function(require, exports, module) {
var exec = require('cordova/exec');

exports.show = function (success, error) {
    exec(success, error, 'SigningBoardPlugin', 'show', []);
};

exports.startSigning = function (opts, success, error) {
    exec(success, error, 'SigningBoardPlugin', 'startSigning', [opts]);
};

exports.setPenWidth = function (penWidth, success, error) {
    exec(success, error, 'SigningBoardPlugin', 'setPenWidth', [penWidth]);
};

exports.setPenColor = function (penColor, success, error) {
    exec(success, error, 'SigningBoardPlugin', 'setPenColor', [penColor]);
};

exports.setStopButtonText = function (stopButtonText, success, error) {
    exec(success, error, 'SigningBoardPlugin', 'setStopButtonText', [stopButtonText]);
};

exports.hide = function (success, error) {
    exec(success, error, 'SigningBoardPlugin', 'hide', []);
};

exports.getSignatureImage = function (success, error) {
    exec(success, error, 'SigningBoardPlugin', 'getSignatureImage', []);
};

exports.getSignatureTrajectory = function (success, error) {
    exec(success, error, 'SigningBoardPlugin', 'getSignatureTrajectory', []);
};

exports.clearSign = function (success, error) {
    exec(success, error, 'SigningBoardPlugin', 'clearSign', []);
};

});
