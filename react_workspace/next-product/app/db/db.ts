import mysql from "mysql2/promise";

const db = mysql.createPool({
    host: "localhost",
    user: "productUser",
    password: "mysql",
    port:3306,
    database: "product",
});

export default db;
