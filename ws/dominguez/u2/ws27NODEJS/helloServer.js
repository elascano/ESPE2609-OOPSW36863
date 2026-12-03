const http = require('node:http')
const hostname = '127.0.0.1'
const port = 5006;
const server = http.createServer((req, res)=> {
    res.statusCode = 200;
    res.setHeader('Content-Type', 'text/html');
    res.end('Hello, <b>Oop Developers!</b> from <i>Mateo Donminguez</i>');
});
server.listen(port, hostname, () => {
    console.log(`Mateo's server running at http://${hostname}:${port}/`);
}) ;