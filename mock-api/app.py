from flask import Flask, request, jsonify
import os
app = Flask(__name__)

@app.route('/external', methods=['POST'])
def external():
    payload = request.get_data(as_text=True)
    return jsonify({"status":"ok","echo":payload})

if __name__ == '__main__':
    port = int(os.environ.get('PORT', 8081))
    app.run(host='0.0.0.0', port=port)
