cordova.define("com.ctbc.tw.plugin.smsuserconsent.SMSUserConsent", function(require, exports, module) {
var exec = require('cordova/exec');

exports.startUserConsent = function (arg0, success, error) {
    exec(success, error, 'SMSUserConsent', 'startUserConsent', [arg0]);
};

});
