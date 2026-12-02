const express = require('express');
const axios = require('axios');
const cors = require('cors');
const path = require('path');

const app = express();
const PORT = 3000;

app.use(cors());
app.use(express.json());
// Streženje statičnih datotek iz mape 'public'
app.use(express.static(path.join(__dirname, 'public')));

// Posredovanje (proxy) zahtev do zaledja na portu 8080
app.all('/api/{*splat}', async (req, res) => {
    try {
        const response = await axios({
            method: req.method,
            url: `http://localhost:8080${req.originalUrl}`,
            data: req.body,
            // 👇 CHANGE THIS LINE: Forward all headers from the frontend
            headers: req.headers 
        });
        res.status(response.status).json(response.data);
    } catch (error) {
        console.error("Proxy Error:", error.message);
        res.status(error.response?.status || 500).json(error.response?.data || { error: "Napaka na strežniku" });
    }
});
app.listen(PORT, () => console.log(`Frontend teče na http://localhost:${PORT}`));