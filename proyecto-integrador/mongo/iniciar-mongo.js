db.getSiblingDB("feria").createUser({
  user: "cajero", pwd: process.env.RECIBOS_PASSWORD,
  roles: [{role:"readWrite",db:"feria"}]
});
