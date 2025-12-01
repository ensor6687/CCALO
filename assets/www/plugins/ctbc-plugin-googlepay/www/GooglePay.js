cordova.define("ctbc-plugin-googlepay.GooglePay", function(require, exports, module) {
var exec = require('cordova/exec');


exports.getActiveWalletId = function(success, error) {
	exec(success, error, 'GooglePay', 'getActiveWalletId', []);
};

exports.checkTokenStatus = function(arg0, success, error) {
	exec(success, error, 'GooglePay', 'checkTokenStatus', [arg0]);
};

exports.checkTokenSelected = function(arg0, success, error) {
	exec(success, error, 'GooglePay', 'checkTokenSelected', [arg0]);
};

exports.createGoogleWalletIfNotExist = function(arg0, success, error) {
	exec(success, error, 'GooglePay', 'createGoogleWalletIfNotExist', [arg0]);
};

exports.getStableHardwareId = function(success, error) {
	exec(success, error, 'GooglePay', 'getStableHardwareId', []);
};

exports.pushTokenize = function(arg0, success, error) {
	exec(success, error, 'GooglePay', 'pushTokenize', [arg0]);
};

exports.requestSelectToken = function(arg0, success, error) {
	exec(success, error, 'GooglePay', 'requestSelectToken', [arg0]);
};

exports.setGooglePayToNFC = function(success, error) {
	exec(success, error, 'GooglePay', 'setGooglePayToNFC', []);
};

});
