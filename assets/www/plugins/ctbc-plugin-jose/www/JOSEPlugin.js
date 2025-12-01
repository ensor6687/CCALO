cordova.define("ctbc-plugin-jose.JOSEPlugin", function(require, exports, module) {
var exec = require('cordova/exec');

exports.generateKeyPair = function (success, error) {
    exec(success, error, 'JOSEPlugin', 'generateKeyPair', []);
};
exports.getPublicKey = function (success, error) {
    exec(success, error, 'JOSEPlugin', 'getPublicKey', []);
};
exports.getSignature = function (arg0, success, error) {
    exec(success, error, 'JOSEPlugin', 'getSignature', [arg0]);
};
exports.deleteKeyPair = function (success, error) {
    exec(success, error, 'JOSEPlugin', 'deleteKeyPair', []);
};

});
