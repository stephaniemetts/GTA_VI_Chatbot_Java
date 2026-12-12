const form = document.querySelector('.chat-form');
const sendButton = document.getElementById('send-button');
const messageInput = document.querySelector('.message-input');
const chatOutput = document.querySelector('.chat-output');
const messageDiv = document.createElement('div');
const questionAskedDiv = document.querySelector('.question-asked');
const questionResponseDiv = document.querySelector('.question-response');

form.addEventListener("submit", function(event) {
  // Stop the browser from performing the default page refresh/redirect
  event.preventDefault(); 
  
  console.log('Message input value:', messageInput.value);

  questionAskedDiv.textContent = messageInput.value;

  questionResponseDiv.textContent = getResponse(messageInput.value);

});


function getResponse(input) {
  //input.fetch();
  return "test answer";
}