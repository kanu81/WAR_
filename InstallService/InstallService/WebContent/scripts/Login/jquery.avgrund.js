/**
 *  jQuery Avgrund Popin Plugin
 *  http://github.com/voronianski/jquery.avgrund.js/
 *
 *  (c) 2012-2013 http://pixelhunter.me/
 *  MIT licensed
 */

(function (factory) {
	if (typeof define === 'function' && define.amd) {
		// AMD
		define(['jquery'], factory);
	} else if (typeof exports === 'object') {
		// CommonJS
		module.exports = factory;
	} else {
		// Browser globals
		factory(jQuery);
	}
}(function ($) {
	$.fn.avgrund = function (options) {
		var defaults = {
			width: 380, // max = 640
			height: 280, // max = 350
			showClose: false,
			showCloseText: '',
			closeByEscape: true,
			closeByDocument: true,
			holderClass: '',
			overlayClass: '',
			enableStackAnimation: false,
			onBlurContainer: '',
			openOnEvent: true,
			setEvent: 'click',
			onLoad: false,
			onUnload: false,
			template: '<p>This is test popin content!</p>'
		};

		options = $.extend(defaults, options);

		return this.each(function() {
			var self = $(this),
				body = $('body'),
				maxWidth = options.width > 640 ? 640 : options.width,
				maxHeight = options.height > 350 ? 350 : options.height,
				template = typeof options.template === 'function' ? options.template(self) : options.template;

			body.addClass('avgrund-ready');

			if ($('.avgrund-overlay').length === 0) {
				body.append('<div class="avgrund-overlay ' + options.overlayClass + '"></div>');
			}

			if (options.onBlurContainer !== '') {
				$(options.onBlurContainer).addClass('avgrund-blur');
			}

			function onDocumentKeyup (e) {
				if (options.closeByEscape) {
					if (e.keyCode === 27) {
						deactivate();
					}
				}
			}

			function onDocumentClick (e) {
				if (options.closeByDocument) {
					if ($(e.target).is('.avgrund-overlay, .avgrund-close')) {
						e.preventDefault();
						deactivate();
					}
				} else if ($(e.target).is('.avgrund-close')) {
						e.preventDefault();
						deactivate();
				}
			}

			function activate () {
				if (typeof options.onLoad === 'function') {
					options.onLoad(self);
				}

				setTimeout(function() {
					body.addClass('avgrund-active');
				}, 100);

				var $popin = $('<div class="avgrund-popin ' + options.holderClass + '"></div>');
				$popin.append(template);
				body.append($popin);
				
				//alert(document.getElementById('profileip').value);
				//Below line is for adding for fancy scroll bar to profiles div
				//$("#boxscroll").niceScroll({touchbehavior:false,cursorcolor:"#0000FF",cursoropacitymax:0.6,cursorwidth:3});
				//Below line is for hiding add profile fields div
				//$("#addNewProfileTable").hide();
				
				enableSelectedProfile();
				
				$('.avgrund-popin').css({
					'width': maxWidth + 'px',
					'height': maxHeight + 'px',
					'margin-left': '-' + (maxWidth / 2 + 10) + 'px',
					'margin-top': '-' + (maxHeight / 2 + 10) + 'px'
				});

				if (options.showClose) {
					$('.avgrund-popin').append('<a href="#" class="avgrund-close">' + options.showCloseText + '</a>');
				}

				if (options.enableStackAnimation) {
					$('.avgrund-popin').addClass('stack');
				}

				body.bind('keyup', onDocumentKeyup)
					.bind('click', onDocumentClick);
			}

			function deactivate () {
				body.unbind('keyup', onDocumentKeyup)
					.unbind('click', onDocumentClick)
					.removeClass('avgrund-active');

				setTimeout(function() {
					$('.avgrund-popin').remove();
				}, 500);

				if (typeof options.onUnload === 'function') {
					options.onUnload(self);
				}
			}

			if (options.openOnEvent) {
				self.bind(options.setEvent, function (e) {
					e.stopPropagation();

					if ($(e.target).is('a')) {
						e.preventDefault();
					}

					activate();
				});
			} else {
				activate();
			}
			
			function enableSelectedProfile() {
				//alert(document.getElementById('profileip').value);
				var profString	=	document.getElementById('profileip').value;
				//alert(profString);
				document.getElementById('production').src	=	"../images/login/img_tick_white.png";
				document.getElementById('sandbox').src		=	"../images/login/img_tick_white.png";
				document.getElementById('qa').src			=	"../images/login/img_tick_white.png";
				//document.getElementById('demo').src	=	"../images/login/img_tick_white.png";
				
				if(profString.indexOf('secure') != -1) {
					document.getElementById('production').src	=	"../images/login/img_tick.png";
					document.getElementById('profileip').value	=	productionUrl;
					document.getElementById('tenant').value		=	"Sales Central";
				}
				if(profString.indexOf('sandbox') != -1) {
					document.getElementById('sandbox').src	=	"../images/login/img_tick.png";	
					document.getElementById('profileip').value	=	sandboxUrl;
					document.getElementById('tenant').value		=	"Sales Central";
				}
				if(profString.indexOf('50.56') != -1) {
					document.getElementById('qa').src	=	"../images/login/img_tick.png";
					document.getElementById('profileip').value	=	qaUrl;
					document.getElementById('tenant').value		=	"RMEDEV";
					//document.getElementById('profileip').value	=	"http://192.168.8.22:8555/ESCloud";
				}
				
			}
			
		});
	};
}));


