cordova.define("ctbc-plugin-apple-wallet.CtbcAppleWallet", function(require, exports, module) {
    var exec = require('cordova/exec');
    var PLUGIN_NAME = 'CtbcAppleWallet';
    
    /**
     * @function isAvailable
     * @description a function to determine if the current device supports Apple Pay Provision
     * @param {Function} [successCallback] - Optional success callback, recieves message object.
     * @param {Function} [errorCallback] - Optional error callback, recieves message object.
     * @returns {Promise<boolean>} - boolean value ensures that wallet is isAvailable
     */
    exports.isAvailable = function(successCallback, errorCallback) {
        exec(successCallback, errorCallback, PLUGIN_NAME, 'isAvailable', []);
    };
    
    /**
     * @function startAddPaymentPass
     * @description a function with the configuration data as a param needed to instantiate a new PKAddPaymentPassViewController object.
     * @param {Object} [cardData] - an object implements cardData Interface
     * @param {Function} [successCallback] - Optional success callback, recieves message object.
     * @param {Function} [errorCallback] - Optional error callback, recieves message object.
     * @returns {Promise<Object>} - an object contains certificates and signatures
     */
    exports.startAddPaymentPass = function(cardData, successCallback, errorCallback) {
        exec(successCallback, errorCallback, PLUGIN_NAME, 'startAddPaymentPass', [cardData]);
    };
    
    /**
     * @function completeAddPaymentPass
     * @description completion handler that takes encrypted card data returned from you server side, in order to get the final response from Apple to know if the card is added succesfully or not.
     * @param {Object} [encCardData] - an object implements encryptedCardData Interface
     * @param {Function} [successCallback] - Optional success callback, recieves message object.
     * @param {Function} [errorCallback] - Optional error callback, recieves message object.
     * @returns {Promise<String>} - A string value either 'success' or 'error'
     */
    exports.completeAddPaymentPass = function(encCardData, successCallback, errorCallback) {
        exec(successCallback, errorCallback, PLUGIN_NAME, 'completeAddPaymentPass', [encCardData]);
    };

    /**
     * @function checkPairedDevices
     * @description to check if there is any paired devices so that you can toggle visibility of 'Add to Watch' button
     * @param {Function} [successCallback] - Optional success callback, recieves message object.
     * @param {Function} [errorCallback] - Optional error callback, recieves message object.
     * @returns {Promise<Object>} object contains boolean value that ensure that there is already a paired Watch
     */
    exports.checkPairedDevices = function(successCallback, errorCallback) {
        exec(successCallback, errorCallback, PLUGIN_NAME, 'checkPairedDevices', []);
    }
    
    exports.closeAppleWallet = function(successCallback) {
        exec(successCallback, null, PLUGIN_NAME, 'closeAppleWallet', []);
    };
    
    exports.getCards = function(successCallback, errorCallback) {
        exec(successCallback, errorCallback, PLUGIN_NAME, 'getCards', []);
    };
    

});
