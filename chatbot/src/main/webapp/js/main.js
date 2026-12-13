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


async function getResponse(input) {
  try {
    const response = await fetch('http://localhost:8080/chatbot/getQuestionResponse', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json'
      },
      body: JSON.stringify({ questionText: input })
    });

    if (!response.ok) {
      throw new Error(`HTTP error! Status: ${response.status}`);
    }

    // FIX: Parse as plain text since your backend returns a plain String
    const result = await response.text(); 
    console.log('Success from backend:', result);
    return result; // FIX: Moved inside try block so 'result' is accessible
  } catch (error) {
    console.error('Error sending data:', error);
  }
}