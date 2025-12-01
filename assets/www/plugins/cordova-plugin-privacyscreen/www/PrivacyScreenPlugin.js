cordova.define("cordova-plugin-privacyscreen.PrivacyScreenPlugin", function(require, exports, module) {
  var exec = require('cordova/exec');

  var PrivacyScreenPlugin = function() {};

  PrivacyScreenPlugin.getSecureFlag = function(success, error) {
    exec(success, error, "PrivacyScreenPlugin", "getSecureFlag");
  };

  PrivacyScreenPlugin.setSecureFlag = function(success, error) {
    exec(success, error, "PrivacyScreenPlugin", "setSecureFlag");
  };

  PrivacyScreenPlugin.clearSecureFlag = function(success, error) {
    exec(success, error, "PrivacyScreenPlugin", "clearSecureFlag");
  };

  module.exports = PrivacyScreenPlugin;
  
});
